class UserWatchMovie extends Thread{
    public void run(){
        for(int i=1;i<=5; i++){
        System.out.println("user watch movie");
        }
    }
     }
     class   DownloadMovie extends Thread{
    public void run(){
        for(int i=1;i<=5; i++){
            System.out.println("dheena");
    }
     }
    }

     public class Multiple{
        public static void main(String[]args){
        UserWatchMovie t1=new  UserWatchMovie();
        DownloadMovie t2=new DownloadMovie();



        t1.start();
        t2.start();
        }
    }