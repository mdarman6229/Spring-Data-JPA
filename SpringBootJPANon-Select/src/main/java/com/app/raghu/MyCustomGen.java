package com.app.raghu;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.id.IdentifierGenerator;

public class MyCustomGen implements IdentifierGenerator {

	@Override
	public Object generate(SharedSessionContractImplementor session, Object object) {
		
		String prefix="MU-PRD-";
		int random=new Random().nextInt();
		random=Math.abs(random);
		
		String sdt=new SimpleDateFormat("ddMMMyy").format(new Date());
		
		
		
		return prefix+sdt+" : "+random;
	}

}
