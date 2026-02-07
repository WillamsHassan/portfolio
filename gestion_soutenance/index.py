import tkinter
from subprocess import call
from tkinter import ttk, Tk
from tkinter import *
from tkinter import messagebox, ttk
from time import strftime
import os


def ACHAT():
        root.destroy()
        """call(["python","ACHAT.py"])"""
        os.popen("ACHAT.py")

        #------Fonction Defectueux-
def Defectueux():

        root.destroy()
        """call(["python","Defectueux.py"])"""
        os.popen("Defectueux.py")


root=Tk()
root.title("Gestion_Materiel")
root.geometry("600x200+400+200")
root.resizable(False,False)

lbltitle = Label(root,text="Gestion_Materiel ",font=("algerian",20,"bold"),bg="cyan",fg="black")
lbltitle.pack(side=TOP,fill=X)

        #-------------- Boutton achats-
btnenregistrer = Button(root,text="Achats",font =("Arial",24),bg="#483088",fg="white",command=ACHAT)
btnenregistrer.place(x=100,y=100 ,width=200)

        #-------------- Boutton defectueux-
btnenregistrer = Button(root,text="Defectueux",font=("Arial",24),bg="#483088",fg="white",command=Defectueux)
btnenregistrer.place(x=300,y=100, width=200)

root.mainloop()





