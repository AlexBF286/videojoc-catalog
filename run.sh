#!/bin/bash
cd /home/alumnet/videojoc-catalog
mvn clean compile exec:java -Dexec.mainClass="videogames.ui.MainApp" -q
