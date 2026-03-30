package Condition;

import java.util.concurrent.locks.ReentrantLock;

public class ConditionExample {

        ReentrantLock lock = new ReentrantLock();
        boolean isAvailable = false;
        Condition condition = lock.newCondition();

        public void produce(){
            try{
                lock.lock();
                if(isAvailable){
                    condition.await();
                }
                isAvailable = true;
                condition.signal();
            }catch (Exception e){

            }finally {
                lock.unlock();
            }
        }

    public void consume(){
        try{
            lock.lock();
            if(!isAvailable){
                condition.await();
            }
            isAvailable = false;
            condition.signal();
        }catch (Exception e){

        }finally {
            lock.unlock();
        }
    }


}
