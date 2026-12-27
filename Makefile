# Makefile for financial-monte-carlo-simulator
.PHONY: build test clean

build:
	mvn compile

test:
	mvn test

clean:
	mvn clean