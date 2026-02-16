package com.springjdbc.SpringAop;


import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import com.springjdbc.SpringAop.aop.*;

public class App 
{
    public static void main( String[] args )
    {
        
        
        
        ApplicationContext context = new ClassPathXmlApplicationContext("com/springjdbc/SpringAop/aop/config.xml");
        
        // here nothing to change the bean get obj of Myintergaceimple and then we call makepayment method
        // while happening the MyAspect class take place and its method @before interfear before above line excute 
        MyAopinterface bean = context.getBean("payment", MyAopinterface.class);
        
        bean.makepayment();
        
        
    }
}
	