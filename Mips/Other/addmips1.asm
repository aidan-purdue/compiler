# Demo program to add two numbers
# @author Aidan Wang
# @version 4/12/2024
.data

	num1:	.word 	49
	num2:	.word	7
	name: .asciiz	"\nHello Vivek!"

.text 

lw	$t0,	num1
lw	$t1	num2
sub 	$t2,	$t0,	$t1

# print the result
li	$v0	1
move 	$a0 	$t2
syscall

# printing "Hello Vivek!"
li	$v0	4
la	$a0	name
syscall


# terminate program
li	$v0	10
syscall 