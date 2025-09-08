# This program prompts the user to enter a number
# It will then compute if the input is odd or even
#
# @author	Aidan Wang
# @version 	April 30, 2024
	
	
	.data

msg: 	.asciiz		"Enter a number:\n"
odd:	.asciiz		"The number is odd"
even:	.asciiz		"The number is even"

	.text

	.globl main

main:

	# Prompts the user to input a number
	li $v0, 4
	la $a0, msg
	syscall
	
	# Takes in the input
	li $v0, 5
	syscall
	move $t0, $v0
	
	# Divides the number by 2
	li $t1, 2
	div $t2, $t0, $t1
	
	#checks if it is odd or even
	mul $t3, $t2, $t1
	beq $t3, $t0, isEven
	j isOdd
	
isEven: 
	li $v0, 4
	la $a0, even
	syscall
	j end
	
isOdd: 
	li $v0, 4
	la $a0, odd
	syscall
	j end
	
end: 
	li $v0, 10
	syscall

