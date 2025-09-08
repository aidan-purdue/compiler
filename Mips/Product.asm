# This program prompts the user to enter two numbers 
# and then outputs their product
#
# @author	Aidan Wang
# @version 	April 30, 2024
	
	
	.data

msg: 		.asciiz		"Enter two numbers:\n"
product:	.asciiz		"The product is: "

	.text

	.globl main

main:

	# Prompts the user to input two numbers
	li $v0, 4
	la $a0, msg
	syscall
	
	# Takes in the first input
	li $v0, 5
	syscall
	move $t0, $v0
	
	# Takes in the second input
	li $v0, 5
	syscall
	move $t1, $v0
	
	# Outputs the product
	li $v0, 4
	la $a0, product
	syscall
	li $v0, 1
	mult $t0, $t1
	mflo $a0
	syscall

