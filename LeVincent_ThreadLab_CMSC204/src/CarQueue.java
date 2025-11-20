import java.util.Queue;
import java.util.Random;
import java.util.LinkedList;

public class CarQueue implements Runnable {

	
	public Queue<Integer> queue;
	public Random random;
	public Thread threadObject;
	
	
	// Constructor method initializing queue and random as new objects and sets the movement through a for loop
	public CarQueue() {
		
		queue = new LinkedList<>();
		random = new Random();
		
		
		// For loop set to a maximum of 6 due to the project's requirements to allow for any number from 0 - 4 to be successfully added.
		for(int i = 0; i < 6; i++) {
			
			queue.add(random.nextInt(4));
			
		}
		
		// Place addToQueue function here
		// addToQueue();
		
	}
	
	
	// Required abstract method by the implementation of Runnable
	public void run() {
			
		try {
			
			// While loop necessary to infinitely run each step of the thread.
			// I initially made the mistake of not including the while loop thinking the process would run, but this made each car only move once.
			while(true) {
				
				// Synchronized function which keeps everything running a single thread at a time. 
				synchronized(queue) {
					
					// A random value between 0 - 4 is assigned into the random object then added into the linked list of "queue". 
					queue.add(random.nextInt(4));
					// Updates after every thread update
					queue.notify();
					
				}
				
				// queue.add(random.nextInt(4));
				// After 1000 ms (1 second), each new thread is updated for its movement. 
				Thread.sleep(1000);
				
			}
				
		}
		// If any interruption occurs in the threads, the exception is caught by the catch method and prints where the error occurs in the console log
		catch(InterruptedException exception) {
				
			exception.printStackTrace();
				
		}
			
	}
	
	
	// addToQueue method which adds allows a random value to be stored in a specific selected thread (one of the three cars from the CarFrame class)
	public void addToQueue() {
		
		// Thread threadObject = new Thread(this);
		
		// If statement which checks if the threadObject is null (or currently has no value/movement)
		if(threadObject == null) {
			
			/*
			 * threadObject then becomes initialized as a new object with a specific car from the CarFrame.
			 * Each threadObject is run by executing the start() method.
			 */
			
			threadObject = new Thread(this);
			threadObject.start();
			
		}
		// threadObject.start();
		
	}
	
	
	// deleteQueue method which returns an integer value due to the linked list object of queue storing only int values for a thread's movement.
	public Integer deleteQueue() {
		
		// Synchronized function which keeps everything running a single thread at a time. 
		synchronized(queue) {
			
			// While loop which checks if the queue for a specific thread is empty
			while(queue.isEmpty()) {
				
				// If true after each infinite loop check, a try and catch method is conducted.
				try {
					
					// Wait function which temporarily stops the queue from functioning
					queue.wait();
					
				}
				// Catch method which catches any InterruptedExceptions that occur and returns null in the console
				catch(InterruptedException exception) {
					
					return null;
					
				}
				
			}
			
			// deleteQueue returns an int value by executing the poll function gathering a specific int value that is intended to be removed from the queue.
			return queue.poll();
			
		}
		
		// return queue.poll();
		
	}
	
	
	
}
