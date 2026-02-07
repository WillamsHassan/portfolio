from subprocess import call
from tkinter import ttk, Tk
import os
from tkinter import *
from tkinter import messagebox



def Seconnecter():
    surnom=txtnomutilistaeur.get()
    mp=txtmdp.get()
    if(surnom=="" and mp==""):
        messagebox.showerror("erreur","veillez remplir les champs")
        txtmdp.delete("0","end")
        txtnomutilistaeur.delete("0","end")

    elif(surnom=="administrateur" and mp=="admin"):
        messagebox.showinfo("information","Bienvennue")
        txtmdp.delete("0","end")
        txtnomutilistaeur.delete("0","end")
        root.destroy()
        os.popen("index.py")
        """call(["python","index.py"])"""
    else:
        messagebox.showwarning("erreur","Erreur de connexion")
        txtmdp.delete("0","end")
        txtnomutilistaeur.delete("0","end")
        
     


root =Tk()
root.title("FENETRE DE CONNEXION")
root.geometry("400x300+450+200")
root.resizable(False,False)
root.configure(background="#091821")


#----------titre de la page-----
lbltitre=Label(root,borderwidth=3,relief=SUNKEN,text="Formulaire De Connexion",font=('Sans serif',25),background="#091821",fg="white")
lbltitre.place(x=0,y=0,width=400)

lblnomutilisateur=Label(root,text="NOM_UTILISATEUR :", font=("arial",12),bg="#091821",fg="white")
lblnomutilisateur.place(x=5,y=100,width=150)

txtnomutilistaeur=Entry(root,bd=4,font=("arial",13))
txtnomutilistaeur.place(x=150,y=100,width=200,height=30)

lblmdp=Label(root,text="MOT_DE_PASSE :", font=("arial",12),bg="#091821",fg="white")
lblmdp.place(x=5,y=150,width=150)

txtmdp=Entry(root,bd=4,show ="*",font=("arial",13))
txtmdp.place(x=150,y=150,width=200,height=30)


#------button de connexion---
btnenregistrer=Button(root,text="CONNEXION",font=("arial",16),bg="#FF4500",fg="white",command=Seconnecter)
btnenregistrer.place(x=150,y=200,width=200)

root.mainloop()


                                                                    