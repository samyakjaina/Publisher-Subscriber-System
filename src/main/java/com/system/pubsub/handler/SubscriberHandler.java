package com.system.pubsub.handler;

import java.util.concurrent.atomic.AtomicInteger;

import com.system.pubsub.entites.Topic;
import com.system.pubsub.subscriber.TopicSubscriber;

public class SubscriberHandler implements Runnable {

	private Topic topic;
	private TopicSubscriber subscriber;

	public SubscriberHandler(Topic topic, TopicSubscriber subscriber) {
		super();
		this.topic = topic;
		this.subscriber = subscriber;
	}

	public Topic getTopic() {
		return topic;
	}

	public void setTopic(Topic topic) {
		this.topic = topic;
	}

	public TopicSubscriber getSubscriber() {
		return subscriber;
	}

	public void setSubscriber(TopicSubscriber subscriber) {
		this.subscriber = subscriber;
	}

	@Override
	public void run() {
		synchronized (subscriber) {
			while (true) {
				int offset = subscriber.getOffset().get();
				while (offset >= topic.getMessages().size()) {
					try {
						subscriber.wait();
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
				subscriber.getSubscriber().message(topic.getMessages().get(offset));
				subscriber.setOffset(new AtomicInteger(offset + 1));

			}
		}
	}

	public void wakeUpIfNeeded() {
		synchronized (subscriber) {
			subscriber.notifyAll();
		}
	}

}
