package com.system.pubsub.subscriber;

import com.system.pubsub.entites.Message;

public class AlertSubscriber implements Subscriber {

	private String id;

	public AlertSubscriber(String id) {
		this.id = id;
	}

	@Override
	public void message(Message message) {
		System.out.println("Received ALERT Message : " + message);
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	@Override
	public String getId() {

		return id;
	}

}
