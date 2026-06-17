package com.alessandrochelo;

public class AttoreUno implements Runnable {
    
     boolean var = true;
     int i = 1;

     public AttoreUno() 
     {

     }

     public void metodoUno()
     {
         new Thread(this).start();
     }

    @Override
    public void run()
     {
        while(var)
         {
             try{
                Thread.sleep(2000);
                System.out.println("Attore Uno: " + i);
                i++;
             }catch(Exception e)
             {
                e.printStackTrace();
             }
             
             if(i == 11)
             {
                 var = false;
             }
         }
    }

}
