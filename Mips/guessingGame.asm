# This program chooses a random number from 0 to 100
# and then the user will try to guess the number. The program
# will tell the user if their guess is too high or too low
#
# @author	Aidan Wang
# @version 	April 30, 2024
	
	
	.data
	
msg: 		.asciiz		"Enter your guess from 0 to 100:\n"
high:		.asciiz		"your guess is too high\n"
low:		.asciiz		"your guess is too low\n"
correct:	.asciiz		"your guess is correct!\n"

	.text


	.globl main

main:
	li $v0, 42
	li $a1, 100
	syscall
	move $t0, $a0
	j input
	
input:
	# prompt user to input value
	li $v0, 4
	la $a0, msg
	syscall
	
	# takes in the input
	li $v0, 5
	syscall
	move $t1, $v0
	
	# checks the guess
	bgt $t0, $t1, under
	bgt $t1, $t0, over
	j win
	
under: 
	# tells user their guess is too low
	li $v0, 4
	la $a0, low
	syscall
	j input

over: 
	# tells user their guess is too high
	li $v0, 4
	la $a0, high
	syscall
	j input
win: 

# tells user their guess is correct 
	li $v0, 4
	la $a0, correct
	syscall
	li $v0 10
	syscall 
