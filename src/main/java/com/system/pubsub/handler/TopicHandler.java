package com.system.pubsub.handler;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import com.system.pubsub.entites.Topic;
import com.system.pubsub.subscriber.TopicSubscriber;

public class TopicHandler {

	private Topic topic;
	private Map<String, SubscriberHandler> map;

	public TopicHandler(Topic topic) {
		super();
		this.topic = topic;
		this.map = new ConcurrentHashMap<>();
	}

	public void publish() {
		for (TopicSubscriber subs : topic.getSubscriber()) {
			startSubscriber(subs);
		}
	}

	public Topic getTopic() {
		return topic;
	}

	public void setTopic(Topic topic) {
		this.topic = topic;
	}

	public Map<String, SubscriberHandler> getMap() {
		return map;
	}

	public void setMap(Map<String, SubscriberHandler> map) {
		this.map = map;
	}

	public void startSubscriber(TopicSubscriber subs) {
		String id = subs.getSubscriber().getId();
		SubscriberHandler subHandler = null;
		if (!map.containsKey(id)) {
			subHandler = new SubscriberHandler(topic, subs);
			map.put(id, subHandler);
			new Thread(subHandler).start();
		}
		subHandler = map.get(id);
		subHandler.wakeUpIfNeeded();
	}

}
