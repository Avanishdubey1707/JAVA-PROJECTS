package spring.com.orm;

import org.springframework.context.ApplicationContext;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import spring.com.orm.dao.StudentDao;
import spring.com.orm.entities.Student;

/**
 * Hello world!
 *h
 */
public class App 
{
    public static void main( String[] args )
    {
       ApplicationContext context=new ClassPathXmlApplicationContext("config.xml");
       StudentDao studentDao = context.getBean("studentDao",StudentDao.class);
       Student student = new Student(2324,"Avanish dubey","Siwan");
       
       int r = studentDao.insert(student);
       System.out.println("done"+r);
    }
}
