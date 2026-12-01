package com.Projects.ProducrManagmentAPI.services;

import java.sql.Date;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Projects.ProducrManagmentAPI.models.InventoryItem;
import com.Projects.ProducrManagmentAPI.models.Order;
import com.Projects.ProducrManagmentAPI.models.Product;
import com.Projects.ProducrManagmentAPI.models.Recipie;
import com.Projects.ProducrManagmentAPI.models.RecipieIngredients;
import com.Projects.ProducrManagmentAPI.reposetory.InventoryRepo;
import com.Projects.ProducrManagmentAPI.reposetory.OrderRepo;

@Service    
public class orderService { 

    private Configuration config;
    private SessionFactory factory;
    private Queue<Order> orderQueue;
    private static BlockingQueue<Order> currentOrder = new LinkedBlockingQueue<Order>(1);
    private static boolean orderIsExecuting = false;
    private OrderRepo orderRepo;
    private InventoryRepo inventoryRepo;

    public orderService(Configuration config,Queue<Order> orderQueue, SessionFactory factory, OrderRepo orderRepo,InventoryRepo inventoryRepo)
    {
        this.config = config;
        this.factory = factory;
        this.orderRepo = orderRepo;
        this.config.addAnnotatedClass(InventoryItem.class);
        this.config.addAnnotatedClass(RecipieIngredients.class);
        this.config.addAnnotatedClass(Product.class);
		this.config.addAnnotatedClass(Recipie.class);
        this.config.addAnnotatedClass(Order.class);
		this.config.configure();
        this.orderQueue = new ArrayDeque<Order>();
    }

    public void addOrder(Order order)
    {
        orderQueue.add(order);
        {
            executeOrder();
        }while(currentOrder.size() > 0);
    }
    
    private boolean executeOrder()
    {   
        if(orderIsExecuting) return false;
		Session session = factory.openSession();
        Order order = currentOrder.peek();
        orderIsExecuting = true;
        try{

            Recipie recipie = order.getRecipie();
            for (RecipieIngredients ingredients: recipie.getRecipieIngredients()) 
            {   
                boolean avalableProducts = true;
                if (inventoryRepo.getProductQuantity(ingredients.getProduct().getId()) < ingredients.getQuantity())
                {
                    avalableProducts = false;
                }
                if(avalableProducts) 
                    {
                        executeOrder(order);
                        currentOrder.poll();
                        Order newOrder = orderQueue.peek();
                        currentOrder.put(newOrder);
                        orderQueue.poll();
                        session.close();
                        return true;
                    }

            }
        }
        catch(Exception e)
        {

        }
        finally
        {   
            orderIsExecuting = false;  
            try{
                session.close();
            }
            catch(Exception e)
            {

            }
            return false;
        }
    }

    private void executeOrder(Order order)
    {   
        //Session session = factory.openSession();
        Recipie recipie = order.getRecipie();
        List<RecipieIngredients> ingredients = recipie.getRecipieIngredients();
        for(RecipieIngredients ingredient: ingredients)
        {
            orderIngredient(ingredient.getProduct().getId(),ingredient.getQuantity());
        }
        orderRepo.addOrder(order);
    }
    
    private void orderIngredient(int productId, double quantity)
    {
        List<InventoryItem> inventory = inventoryRepo.getInventoryItems(productId);
        var remeiningQuantity = quantity;
        for(InventoryItem item: inventory)
        {   
            if(remeiningQuantity <= 0) break;
            else if(item.getQuantity() >= remeiningQuantity)
            {   
                var temp = remeiningQuantity;
                remeiningQuantity = 0;
                item.setQuantity(item.getQuantity()-temp);
            }
            else
            {
                remeiningQuantity -= item.getQuantity();
                item.setQuantity(0);
            }
        }
        inventoryRepo.updateInventory(inventory);

    }

}
