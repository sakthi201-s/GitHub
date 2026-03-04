package employee_task_management;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
	static Scanner obj =new Scanner(System.in);
	static ArrayList<addEmpDetail> emp_detail=new ArrayList<addEmpDetail>();
	static task t1=new task();
	public static void main(String[]args)
	{
		Main.addEmp(101,"siva",new task(1,"login"));
		Main.addEmp(102, "sakthi", new task(1,"registeration"));
		Main.Display();
		t1.addTask(new task(1,"login"));
		t1.filtertask(1);
		modify(101);
	}
	
	
	public static void addEmp(int id,String name,task task1)
	{
		
		emp_detail.add(new addEmpDetail(id,name,task1));
	}
	
	
	public static void Display()
	{
		for(addEmpDetail emp: emp_detail)
		{
			System.out.println("emp_id:"+emp.emp_id+"\nemp_name:"+emp.emp_name+" \nno of task"+ emp.task_assi);
			System.out.println("");
		}
	}
	
	
	public static void modify(int id)
	{
		for(addEmpDetail emp:emp_detail)
		{
			if(emp.emp_id==id)
			{
				int task_id=obj.nextInt();
				String name=obj.next();
				String task_name=obj.next();
				task task1=new task(task_id,task_name);
				emp.emp_name=name;
				if(!(emp.task_assi.contains(task1)))
				{
					emp.task_assi.add(task1);
				}
			}
		}
	}
	
	
	
}
