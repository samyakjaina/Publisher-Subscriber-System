package com.system.pubsub.subscriber;

import com.system.pubsub.entites.Message;

public class NewsSubscriber implements Subscriber {
	private String id;

	public NewsSubscriber(String id) {
		this.id = id;
	}

	@Override
	public String getId() {

		return id;
	}

	@Override
	public void message(Message message) {
		System.out.println("Received NEWS Message : " + message);
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

}
