# Physics Engine - Particle Fluids

A Java Swing based custom physics engine that simulates a large number of particles in a frictionless environment that aims to replicate fluid dynamics in some way. 

## Features

* Resettable Workspace
* Gravity (Semi accurate lol)
* Real-time Simulation
* Customisable simulation size
* Attract and Repel Mouse interaction
* Fun!

## Preview

<img src="PreviewImages/fluiddemo.gif" width="400">

## How to Manually Run

1. Clone the repo
2. Open in any Java IDE of choice - I use eclipse so there are IDE specific files here but your editor should ignore them 
3. Run the main Java class :)

## Pre-Built Runnable JAR

* Go to the **releases** on this repo
* Download and (extract if need) the whole .JAR file
* Navigate to the directory of the downloaded jar
* Run the command **java -jar PhysicsEngine_ParticleFluids.jar** Making sure you have the latest JVM installed on your machine :)
* Play the project :D

## Instructions

* Resetting the simulation spawns the set amount of particles back at the top left corner
* Use the text field to enter a particle amount between 1 - 7000
* Then press the reset button for it to take effect
* At any time, you can hold left mouse button to create the artificial force originating at your mouse position


## Why I Made It?

I combined my love for physics and programming and created this :) I have many more physics based projects planned 
and already am working on a full custom engine which will hopefully be released soon :O
I think simulating something like a fluid is pretty cool so i decided to do that + add some layer of interaction to it 
to make it even more epic. I hope you like the project, even though it sucks :>

## Code Info

I have added grid partitioning based collision detection to make it much more optimised for larger quantities of particles. Still i know it's far from 
perfect and i have not got the full implementation, it is about x4 better than my previous detection ;-; allowing for much more particles to be 
simulated, Especially if you have a good pc, i mean anything better than my crap laptop lmao.
I have damped the repulsion force to give that "fluid like" motion if you where wondering. It is NOT strict elastic collisions
I know there is a bunch more optimizations that can be made and feel free to tell me how bad the code is but i am happy running 4000 particles with no issues ^^
Yes i am aware this is obviously not how fluids behave in real life and this isn't supposed to be a super accurate physics sim, jut a replication.
please physicists, don't come after me.


