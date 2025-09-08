# This program prompts the user to three numbers: a start, an end, and a step size
# It will then loop through from start to end using the step size
# and output all the steps
#
# @author	Aidan Wang
# @version 	April 30, 2024
	
	
	.data

low: 	.asciiz		"Enter a low:\n"
high: 	.asciiz		"Enter a high:\n"
step: 	.asciiz		"Enter a step size:\n"
space: 	.asciiz		" "

	.text

	.globl main

main:

	# Prompts the user to input a low
	li $v0, 4
	la $a0, low
	syscall
	li $v0, 5
	syscall
	move $t0, $v0
	
	# Prompts the user to input a high
	li $v0, 4
	la $a0, high
	syscall
	li $v0, 5
	syscall
	move $t1, $v0
	
	# Prompts the user to input a step size
	li $v0, 4
	la $a0, step
	syscall
	li $v0, 5
	syscall
	move $t2, $v0
	
	#loops through
	j loop
	
loop:
	#ends the loop if low > high
	bgt $t0, $t1, end
		
	#outputs the step
	move $a0, $t0
	li $v0 1
	syscall
	la $a0, space
	li $v0, 4
	syscall
	
	#adds a step size
	addu $t0, $t0, $t2
	
	#loops again
	j loop
	
end: 
	li $v0, 10
	syscall