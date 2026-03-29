package com.system.pubsub.entites;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;

import com.system.pubsub.subscriber.TopicSubscriber;

public class Topic {

	private String id;
	private String name;
	private List<Message> messages;
	private List<TopicSubscriber> subscribers;

	public Topic(String name, int pool) {
		super();
		this.id = UUID.randomUUID().toString();
		this.name = name;
		this.messages = new CopyOnWriteArrayList<>();
		this.subscribers = new ArrayList<>();
	}

	public String getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public void addSubscriber(TopicSubscriber subs) {
		this.subscribers.add(subs);
	}

	public void removeSubscriber(TopicSubscriber subs) {
		this.subscribers.remove(subs);
	}

	public List<TopicSubscriber> getSubscriber() {
		return subscribers;
	}

	public void addMessages(Message message) {
		this.messages.add(message);
	}

	public List<Message> getMessages() {
		return messages;
	}

//
//	public void publish(Message message) {
//		for (TopicSubscriber subs : subscribers) {
//			service.submit(() -> {
//				try {
//					subs.message(message);
//				} catch (Exception e) {
//					e.printStackTrace();
//				}
//			});
//		}
//	}
//
//	public void shutdown() {
//		System.out.println("PubSubService shutting down...");
//		try {
//			service.shutdownNow();
//		} catch (Exception e) {
//			e.printStackTrace();// TODO: handle exception
//		}
//		System.out.println("PubSubService shutdown complete.");
//
//	}

}
