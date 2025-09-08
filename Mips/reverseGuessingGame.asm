# This program prompts the user to choose a number from 1 to 100
# and then guesses that number
#
# @author	Aidan Wang
# @version 	April 30, 2024
	
	
	.data
	
Prompt: 		.asciiz		"\nPlease choose a number from 1 to 100. The program will then try to guess the number. Input \"0\" when you have chosen:\n"
Error: 			.asciiz 	"\nError, please type a valid input: \n"
Guessfirst:		.asciiz 	"\nis your number "
Guesslast:		.asciiz 	"? Input \"0\" if yes, \"1\", if my guess is over, or \"2\" if my guess is under: \n"
Tanks: 			.asciiz 	"\nThanks for playing ^.^"

	.text


	.globl main

main:
	# prompts user
	li $v0, 4
	la $a0, Prompt
	syscall
	j input
	
input: 

	# takes in the input
	li $v0, 5
	syscall
	move $t1, $v0
	
	#checks if user is done
	li $t2, 0
	bne $t1, $t2, ero
	j next
	
ero: 
	# tells the user there is an error
	li $v0, 4
	la $a0, Error
	syscall
	j input
	
 next: 
 	# sets the bounds and guess
	li $s0, 1
	li $s1, 101
	li $s2, 50
	li $s3, 0
	li $s4, 1
	li $s5, 2
	j guessing	

guessing:
	#Guesses
	li $v0, 4
	la $a0, Guessfirst
	syscall
	li $v0, 1
	move $a0, $s2
	syscall
	li $v0, 4
	la $a0, Guesslast
	syscall
	j round

round: 
	
	#takes input
	li $v0, 5
	syscall
	move $t3, $v0
	
	beq $t3, $s3 win
	beq $t3, $s4 greater
	beq $t3, $s5 lesser
	j erro
	
erro:
	# tells the user there is an error
	li $v0, 4
	la $a0, Error
	syscall
	j round

greater:
	# Change guess
	addu $t7, $s0, $s2
	move $s1, $s2
	div $t7, $s5
	mflo $s2
	j guessing

lesser:

	# Change guess
	addu $t7, $s1, $s2
	move $s0, $s2
	div $t7, $s5
	mflo $s2
	j guessing

win: 
	# Thanks the user for playing
	li $v0, 4
	la $a0, Tanks
	syscall
	li $v0 10
	syscall
	
	
