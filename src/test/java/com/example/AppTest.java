package com.example;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;
import junit.framework.Assert;
/**
 * Unit test for simple App.
 */
public class AppTest 
    extends TestCase
{
   public void testAdd(){
       App app=new App();
       int result=app.add(2,3);
       System.out.println("Running test 2+3="+result);
       Assert.assertEquals(5,result);
}

}
