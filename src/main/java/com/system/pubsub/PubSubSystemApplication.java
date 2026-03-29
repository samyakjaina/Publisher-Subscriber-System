package com.system.pubsub;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import com.system.pubsub.entites.Message;
import com.system.pubsub.entites.Topic;
import com.system.pubsub.handler.TopicHandler;
import com.system.pubsub.subscriber.Subscriber;
import com.system.pubsub.subscriber.TopicSubscriber;

public class PubSubSystemApplication {

	private Map<String, TopicHandler> topics;
	private volatile static PubSubSystemApplication instance = null;

	private PubSubSystemApplication() {
		topics = new ConcurrentHashMap<String, TopicHandler>();
	}

	public static PubSubSystemApplication getInstance() {
		if (instance == null) {
			synchronized (PubSubSystemApplication.class) {
				instance = new PubSubSystemApplication();
			}
		}
		return instance;
	}

	public Topic createTopic(String name) {
		Topic topic = new Topic(name, 5);
		topics.put(name, new TopicHandler(topic));
		System.out.println("Topic is Created");
		return topic;
	}

	public void subscribe(String topicName, Subscriber subscriber) {
		TopicHandler topicHandler = topics.get(topicName);
		if (topicHandler == null)
			throw new IllegalArgumentException("Topic not found: " + topicName);
		topicHandler.getTopic().addSubscriber(new TopicSubscriber(subscriber));
		System.out.println("Subscriber '" + subscriber.getId() + "' subscribed to topic: " + topicName);
	}

	public void unsubscribe(String topicName, Subscriber subscriber) {
		TopicHandler topicHandler = topics.get(topicName);
		if (topicHandler != null)
			topicHandler.getTopic().removeSubscriber(new TopicSubscriber(subscriber));
		System.out.println("Subscriber '" + subscriber.getId() + "' unsubscribed from topic: " + topicName);
	}

	public void publish(String topicName, String message) {
		TopicHandler topicHandler = topics.get(topicName);
		if (topicHandler == null)
			throw new IllegalArgumentException("Topic not found: " + topicName);
		topicHandler.getTopic().addMessages(new Message(message));
		topicHandler.publish();
	}

//	public void shutdown() {
//		for (Map.Entry<String, Topic> entry : topics.entrySet()) {
//			entry.getValue().shutdown();
//		}
//	}

}
