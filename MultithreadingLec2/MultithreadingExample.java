package MultithreadingLec2;

public class MultithreadingExample {
    public static void main(String args[]){
        SharedResource sharedResource = new SharedResource(3);

        Thread producerThread = new Thread(() ->{
           try{
               for(int i =0; i<=6 ; i++){
                   sharedResource.produce(i);
               }
           }catch (Exception exception){

           }
        });

        Thread consumerThread = new Thread(() ->{
           try{
               for(int i = 0; i<=6;i++){
                   sharedResource.consume();
               }
           }catch (Exception exception){

           }
        });
    }
}
