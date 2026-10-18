 class Even extends Thread{
    public void run(){
        for(int i=0;i<=100;i++){
            if(i%2==0){
                System.out.println(i);
                try {
                    Thread.sleep(2000); 
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }
 }

 class Odd extends Thread{
    public void run(){
        for(int j=0;j<=100;j++){
            if(j%2!=0){
                System.out.println(j);
                try {
                    Thread.sleep(5000); 
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }
 }



public class even_odd_thread {
    public static void main(String args[]){
        new Even().start();
        new Odd().start();
    }
}

