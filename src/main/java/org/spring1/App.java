package org.spring1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
            // Normal Java
        //        Alien alien =new Alien();
        //        alien.code();

        // Below line also create objects when the scope is singleton .
        ApplicationContext context =new ClassPathXmlApplicationContext("spring.xml");

        Alien alien = (Alien) context.getBean("alien");
        alien.code();
    }
}
