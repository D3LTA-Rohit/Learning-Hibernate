# Learning-Hibernate

This repository contains the programs related to Hibernate Framework. 

Hibernate is an ORM (Object Relational Mapping) framework. ORM helps to map database tables directly to objects of classes.

Most of the concepts are covered like - Insertion and Reading data from database, mappings (One-to-One, One-to-Many, Many-to-One and Many-to-Many), Pagination, HQL, NativeSQL, Hibernate Object states, Caching (First Level (L1) Cache, Second Level (L2) Cache and Query Cache), etc.<br>

Configuration is done with config.xml files.<br>

Database used - MySQL

This is a MAVEN project and related pom.xml is included that contain necessary dependencies.<br>

Dependencies -
<br>1. hibernate-core
<br>2. mysql-connector-j (for MySQL Database)
<br>3. hibernate-jcache
<br>4. cache-api (Classes and Interfaces for L2 caching)
<br>5. ehcache (cache provider)

NOTE: If you want to run the program in your local system remember to change url, user and password in cfg.xml files.<br>
Also Hibernate 7.4.4 version is used and some methods have been deprecated and replaced with other methods like get() is deprecated and find() is used in latest versions.