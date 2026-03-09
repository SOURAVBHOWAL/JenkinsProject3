package com.git;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Rounding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BigDecimal d=new BigDecimal("123.84943");
		BigDecimal r=d.setScale(2, RoundingMode.HALF_UP);
		System.out.println(r);
	}

}
