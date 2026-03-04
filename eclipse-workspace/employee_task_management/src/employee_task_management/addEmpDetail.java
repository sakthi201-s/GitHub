package employee_task_management;

import java.util.ArrayList;

public class addEmpDetail {
	int emp_id;
	String emp_name;
	ArrayList<task> task_assi;
	
	
	addEmpDetail(int id,String name,task task1)
	{
		emp_id=id;
		emp_name=name;

		this.task_assi = new ArrayList<>();
        this.task_assi.add(task1);

//		task_assi.add(task1);
	}
	
	
	void addTask(task task1)
	{
		task_assi.add(task1);
	}
	
}
