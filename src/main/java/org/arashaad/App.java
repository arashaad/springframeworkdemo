package org.arashaad;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml"); // creating the spring container and config is "spring.xml"
        Alien obj = (Alien)context.getBean("alien"); // getBean gives you the object //"alien" is the bean ID
        //obj.setAge(21);
        System.out.println(obj.getAge());
        obj.code();

//        Alien obj2 = (Alien)context.getBean("alien");
//        System.out.println(obj2.age);
    }
}
