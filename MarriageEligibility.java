package com.codegnan.exceptions;

public class MarriageEligibility {
 public void eligibility(int age) throws TooYoungException, TooOldException {
	 if(age<18) {
		 throw new TooYoungException("Marriage cannot be approved,if age is below 18 years.");
		 }else {
			 if(age>60) {
				 throw new TooOldException("Marriage cannot be approved,if age is below 18 years.");
			 }else {
			System.out.println("Marriage approved.you will"+"get best match details through e-mail"); 
			 }
		 }
 }
	public static void main(String[] args) {
		MarriageEligibility checker=new MarriageEligibility();
		try {
			checker.eligibility(27);
			}catch (TooYoungException e) {
				e.printStackTrace();
				}catch(TooOldException e) {
					e.printStackTrace();
				}

	}

}
