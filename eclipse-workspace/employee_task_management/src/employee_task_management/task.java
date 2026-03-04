package employee_task_management;

import java.util.ArrayList;

public class task {
	int task_id;
	String task_name;
	ArrayList<task> arr=new ArrayList<>();
	task()
	{
		System.out.println();
	}
	task(int task_id,String name)
	{
		this.task_id=task_id;
		this.task_name=name;
	}
	public void addTask(task task1)
	{
		arr.add(task1);
	}
	public  void filtertask(int n)
	{
		for(task task1:arr)
		{
			if(task1.task_id==n)
			{
				System.out.println("Task_id:"+task1.task_id+"\nTask_name:"+task1.task_name);
			}
		}
	}
}
