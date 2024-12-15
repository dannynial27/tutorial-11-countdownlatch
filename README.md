[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/aOfJAXJW)
## Your Info:
1. Matric Number:294692
1. Name: MUHAMMAD DANIAL BIN MOHD FARIS

## Notes:

1. https://github.com/zhamri/stiw3054_CountDownLatch

## Instruction:

You are developing a Java program to simulate a factory production line. The production line consists of three workers, each responsible for a different task: Worker-1 for the quiz, Worker-2 for the assignment, and Worker-3 for the group project. The workers need to coordinate their tasks using the `CountDownLatch` class to ensure that the final product is assembled only when all tasks are completed. The carry marks for the final exam will be released once the lecturer marks the quiz, assignment, and group project.

Design and implement a Java program that meets the following requirements:

1. Define a WorkerThread class that extends Thread. Each worker thread should have a unique name (Worker-1, Worker-2, Worker-3) and a reference to a shared CountDownLatch object.

2. In the WorkerThread class, simulate the time taken by each worker to complete their task by causing the thread to sleep for a random duration between 1 and 5 seconds.

3. Implement a ProductionLine class that contains the main method. In the ProductionLine class, create a CountDownLatch object with an initial count of 3, representing the number of tasks (quiz, assignment, group project).

4. In the ProductionLine class, create and start three WorkerThread objects, passing the shared CountDownLatch object and the unique name for each worker.

5. Implement the necessary synchronization using the CountDownLatch object to ensure that the final product assembly starts only when all workers have completed their tasks.

6. Print appropriate messages to indicate the progress of the production line, such as when each worker completes their task and when the final product is assembled.

1. The program file which has the main method should be named `App.java` and placed in the `src/main/java/my/uum/` folder.

1. Screenshot the result and upload it to this repo too.


## Your Output/Result

![image](https://github.com/user-attachments/assets/2d9be683-bc22-409c-8bfa-83bfa0606bee)

