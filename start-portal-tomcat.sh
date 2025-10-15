#!/bin/bash
# by shifu@moHitek.net
cd ~
 ln -sf /srv/ext/sample/trainee25XXsample-portal
 cd trainee25XXsample-portal/ 
# used only for testing
  source /usr/local/sbin/sdk-install
  	mvn install -DskipTests

# For dev use install to compile
#  mvn install

# TomRun used to run the portal in development 
#  cd training25XXsample-portal-lab/trainee25XXsample-portal-lab1
#	mvn tomcat7:run

  source /usr/local/sbin/sdk-install
  # This will skip all tests from lab0 and  failed compilera
  cd _courses/training25XXsample-portal-lab/
	mvn install -DskipTests
	# 
	cd trainee25XXsample-portal-lab1
	  mvn tomcat7:run
