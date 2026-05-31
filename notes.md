# Flow for the endpoints of the master node:
- GET ""/status/{id}"
- - Fetch data from the database where id = ${id}


- GET "/getTask"
- - Fetch the task next in Queue: The task next in queue will have the highest f(p, t) value;


- POST "/queueJob"
- - Add a task in the queue and arrange it in the queue
- - - Request Body:
      {
        "payload": "A sample payload",
        "priority": "int between 1 and 10" // 1- Highest priority and 10 - lowest priority
      }
- - - function to calculate final priority based based on time queued and priority
      f(p, t) = w*(p - 1) + (t_now - timestamp);
      f(p, t) = w * (p - 1) - timestamp + t_now;
      since t_now is constant we can ignore it:
      
      f(p, t) = w * (p - 1) - timestamp //this function is O(1)

      lower timestamp = higher value
      lower priority = higher value
      highest value = first task to execute


# Additional Features:
- Timeout: When a job isn't finished within N seconds, the server reassigned the job in queue
- No two workers can get the same job, even if they request at the same millisecond.
- Stuck worker detection without using a hearbeat mechanism


# Database Schema

- int JobId primary key
- String jobPayload
- String jobStatus
- int funcValue
- 
