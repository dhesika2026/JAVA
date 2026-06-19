class MyThread extends Thread{
    @override
    public void run(){
        for(int i=1,i<=5; i++){
            System.out.println(getName()+"-count:"+i);
            try{
                Thread.sleep(500); //Sleep for 0.5 seconds
    }
    catch(InterruptedException e){
        System.out.println(e);
    }
        
} 
}
}
public class SinglethreadEx{
public static void main(String[] args){
    MyThread t1=new MyThread();
     MyThread t2=new  MyThread();

     t1.setName("Thread A");
     t2.setName("Thread B");

     t1.start(); //calls run() in a new thread
     t2.start();
    
}
}
    