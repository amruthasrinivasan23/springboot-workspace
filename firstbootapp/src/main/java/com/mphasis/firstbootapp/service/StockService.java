package com.mphasis.firstbootapp.service;

import java.util.Random;

public class StockService {

	public int getStock(String pid) {
		return new Random().nextInt((100));
	}
	
}
