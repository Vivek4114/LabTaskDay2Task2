package com.nit.main;

import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.nit.sbean.ExamResultProcessor;

public class DisplayExamResult {

	public static void main(String[] args) {
		FileSystemXmlApplicationContext ctx = new FileSystemXmlApplicationContext("src/com/nit/config/appconfig.xml");
		ExamResultProcessor bean= (ExamResultProcessor) ctx.getBean("erp");
		System.out.println("Average is : " + bean.calculateAverage());
	}

}
