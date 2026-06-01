package com.nit.sbean;

public class ExamResultProcessor {
	SubjectMarks subjectmarks;

	public ExamResultProcessor(SubjectMarks subjectmarks) {
		System.out.println("ExamResultProcessor.ExamResultProcessor() : 1 param Constructor ");
		this.subjectmarks = subjectmarks;
	}
	
	public int calculateTotal() {
		return subjectmarks.subjectA + subjectmarks.subjectB + subjectmarks.subjectC;
	}

	public double calculateAverage() {
		return calculateTotal()/3;
	}
 	 
}
