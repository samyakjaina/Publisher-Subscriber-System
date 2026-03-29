package com.system.pubsub.subscriber;

import java.util.concurrent.atomic.AtomicInteger;

public class TopicSubscriber {

	private AtomicInteger offset;
	private Subscriber subscriber;

	public TopicSubscriber(Subscriber subscriber) {
		super();
		this.offset = new AtomicInteger(0);
		this.subscriber = subscriber;
	}

	public AtomicInteger getOffset() {
		return offset;
	}

	public void setOffset(AtomicInteger offset) {
		this.offset = offset;
	}

	public Subscriber getSubscriber() {
		return subscriber;
	}

	public void setSubscriber(Subscriber subscriber) {
		this.subscriber = subscriber;
	}

}
