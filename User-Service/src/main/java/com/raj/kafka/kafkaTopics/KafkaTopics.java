package com.raj.kafka.kafkaTopics;

public class KafkaTopics {
	
	public static final String USER_TOPIC = "user-events";
	
}
//for seeing the User data
/*bin\windows\kafka-console-consumer.bat ^
--topic user-events ^
--from-beginning ^
--bootstrap-server localhost:9092*/

//for seeing the Topics name
/*bin\windows\kafka-topics.bat --list --bootstrap-server localhost:9092*/





