import http
from http.client import responses
from msilib.schema import ComboBox
import textwrap
import tkinter
from cProfile import label
from email import message
from optparse import Values
from textwrap import fill
from tkinter import *
from subprocess import call
from tkinter import messagebox, ttk
import tempfile
import random
from time import strftime
import mysql.connector
from PIL import ImageTk, Image
import os
import re
import mysql
from tkcalendar import Calendar
from fpdf import FPDF
import datetime


def showcalendar():
    top = Toplevel()
    top.geometry("295x255")
    top.title("Date Picker")
    top.resizable(False, False)
    cal = Calendar(top, selectmode='day', day=280, mont=10, year=2022, width=300, height=275)
    cal.pack()
    valider = Button(top, text="OK", command=lambda: grad_date())
    valider.place(x=135, y=195, width=40, height=40)

    def grad_date():
        date.set(cal.get_date())


def Retour():
    """root.destroy()"""
    call(["python", "index.py"])


def appeler():
    mabase = mysql.connector.connect(host="localhost", user="root", password="", database="achat")
    meconnect = mabase.cursor()
    meconnect.execute("select*from tb_achat")
    for row in meconnect:
        table.insert('', END, value=row)
    mabase.close()


def ajouter():
    Telephone = txtTelephone.get()
    fournisseur = txtfournisseur.get()
    structure = txtstructure.get()
    source = txtsource.get
    prix = txtprix.get()
    quandite = txtqte.get()
    numero_serie = txtNumero.get()
    materiel = txtmateriel.get()
    totalbruite = txt_totalbruit.get()
    print(type(totalbruite))
    taxe = txt_taxe.get()
    totalbruite = DoubleVar()
    taxe = DoubleVar()
    date = lbldate.get()
    totalNnet = txt_totalnet.get()
    totalNnet = DoubleVar()
    chaine = r"^6[0-9]{2}([ .-]?[0-9]{3}){2}"
    if prix != "" and quandite != "":
        m = int(prix) * int(quandite)
        print(type(prix), type(quandite))
        l.append(m)
    if (
            txtmateriel.get() == "" or txtfournisseur.get() == "" or txtNumero.get() == "" or txtTelephone.get() == "" or txtprix.get() == "" or txtqte.get() == ""):
        messagebox.showerror("Erreur", "Veuillez remplir les champs !")
    elif (re.search(chaine, txtTelephone.get())) is None:
        messagebox.showerror("erreur", "Veillez entrer un telephone valide")

    else:
        print(type(totalbruite))
        print(type(totalNnet))
        bruite.set(str("%.2f" % (sum(l))))
        print(totalbruite)
        taxes.set(str("%.2f" % ((((sum(l)) - (taxe.get())) * 95) / 100)))
        totalNnets.set(str("%.2f" % (((sum(l)) + ((((sum(l)) - (int(prix))) * 95) / 100)))))
        mabase = mysql.connector.connect(host="localhost", user="root", password="", database="achat")
        meconnect = mabase.cursor()

        try:
            mabase = mysql.connector.connect(host="localhost", user="root", password="", database="achat")
            meconnect = mabase.cursor()
            print(lbldate)

            meconnect.execute(
                "INSERT INTO tb_achat(numero_serie,fournisseur,telephone,materiel,prix_achat,quandite,structure,source,total,taxe,taux_tc,Dates) VALUES(%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s)",
                (
                    txtNumero.get(),
                    txtfournisseur.get(),
                    txtTelephone.get(),
                    txtmateriel.get(),
                    txtprix.get(),
                    txtqte.get(),
                    txtstructure.get(),
                    txtsource.get(),
                    txt_totalbruit.get(),
                    txt_taxe.get(),
                    txt_totalnet.get(),
                    lbldate.get(),
                ))
            print("e")
            mabase.commit()
            derniernumero_serie = meconnect.lastrowid
            messagebox.showinfo("information", "Achat ajouter")
            table.delete(*table.get_children())
            appeler()

            """root.destroy()"""

            """call(["python", "ACHAT.py"])"""
        except Exception as e:
            print(e)
            # RETOUR

        mabase.close()


def select(a):
    select_item = table.focus()
    detail = table.item(select_item)
    numero.set(detail["values"][0])
    fournisseur.set(detail["values"][1])
    Telephone.set(detail["values"][2])
    materiel.set(detail["values"][3])
    prix.set(detail["values"][4])
    qte.set(detail["values"][5])
    source.set(detail["values"][6])
    structure.set(detail["values"][7])
    bruite.set(detail["values"][8])
    taxes.set(detail["values"][9])
    totalNnets.set(detail["values"][10])
    date.set(detail["values"][11])


def modifier():
    structure = txtstructure.get()
    source = txtsource.get()
    numero_serie = txtNumero.get()
    fournisseur = txtfournisseur.get()
    Telephone = txtTelephone.get()
    materiel = txtmateriel.get()
    prix_achat = txtprix.get()
    quandite = txtqte.get()
    total = txt_totalbruit.get()
    taxe = txt_taxe.get()
    taux_tc = txt_totalnet.get()
    date = lbldate.get()

 
    try:
        mabase = mysql.connector.connect(host="localhost", user="root", password="", database="achat")
        meconnect = mabase.cursor()
        meconnect.execute("UPDATE tb_achat SET fournisseur=%s,telephone=%s,materiel=%s,prix_achat=%s,quandite=%s,structure=%s,source=%s,total=%s,taxe=%s,taux_tc=%s,Dates=%s WHERE numero_serie=%s",
        (fournisseur,Telephone,materiel,prix_achat,quandite,structure,source,total,taxe,taux_tc,date,numero_serie))
        mabase.commit()
        derniernumero_serie = meconnect.lastrowid
        if(
            txtmateriel.get() == "" or txtfournisseur.get() == "" or txtNumero.get() == "" or txtTelephone.get() == "" or txtprix.get() == "" or txtqte.get() == ""):
            messagebox.showerror("Erreur", "Veuillez remplir les champs !")
        else:
            messagebox.showinfo("information", "Element modifier avec succes")
        table.delete(*table.get_children())
        appeler()
        """root.destroy()"""
        """call(["python", "ACHAT.py"])"""
    except Exception as e:
        print(e)
        # RETOUR
        mabase.rollback()
        mabase.close()


def supprimer():
    numero_serie = txtNumero.get()
    fournisseur=txtfournisseur.get()

 
  
    try:
      
        mabase = mysql.connector.connect(host="localhost", user="root", password="", database="achat")
        meconnect = mabase.cursor()
        meconnect.execute(f"DELETE FROM tb_achat WHERE numero_serie='{numero_serie}'")
        mabase.commit()
        derniernumero_serie = meconnect.lastrowid
        if(
            txtmateriel.get() == "" or txtfournisseur.get() == "" or txtNumero.get() == "" or txtTelephone.get() == "" or txtprix.get() == "" or txtqte.get() == ""):
            messagebox.showerror("Erreur", "Veuillez remplir les champs !")
        else:
            messagebox.showinfo("information", "supprimer avec succes")
        table.delete(*table.get_children())
        appeler()

        """root.destroy()"""
        """call(["python","ACHAT.py"])"""
    except Exception as e:
        print(e)
        # RETOUR
        mabase.rollback()
        mabase.close()


"""def sauvegarder():
    mabase = mysql.connector.connect(host="localhost", user="root", password="", database="achat")
    meconnect=mabase.cursor()
    op = messagebox.askyesno("Sauvegarder","Voulez-vous sauvegarder les enregistrements?")
    if op   == True:
        donneFacture = table.get(1.0,END)
        fi = open("E:\Bureau\projet python\gestion_soutenance"+str(table.get())+".txt","w")
        fi.write(donneFacture)
        messagebox.showinfo("Sauvegarder",f"La facture numéro {table.get()} a été enregistré avec succès")
        fi.close()"""


def imprimer():
    '''mabase = mysql.connector.connect(host="localhost", user="root", password="", database="achat")
    meconnect = mabase.cursor()'''
    class PDF(FPDF):
        def header(self):
            self.set_font("helvetica","B",10)
            self.cell(5,20,'MINFOF',border=False)
            self.ln(6)

            self.set_font("helvetica","B",10)
            self.cell(5,20,'TEL:22234959',border=False)
            self.ln(6)

            self.set_font("helvetica","B",10)
            self.cell(5,20,'SITE: http://www.minfof.com ',border=False)
            self.ln(6)
            self.set_font("helvetica","B",10)
            self.cell(5,20,'siege: YAOUNDE',border=False)
            self.ln(6)

            self.cell(5,20,"Statut:Entreprise publiqe",border=False)
            self.ln(6)
            self.set_font("helvetica","B",10)

            self.set_line_width(1)
            self.image("minfof.jpg",155,20,40)
            self.ln(10)
          
            self.set_left_margin(23)
            self.set_font("helvetica", "B", 20)
            self.cell(0,40,"LISTES DES MATERIELS ET LOGICIELS",border=False,align="C")
            self.ln(40)

        def footer(self):
            self.set_y(-15)
            self.set_font('helvetica','I',10)
            self.cell(0,10,f'Date:{datet}')
            self.cell(0,10,f'Page {self.page_no()}/{1}',align='C')

    pdf=PDF('P','mm','Letter')
    datet= datetime.datetime.today()
    pdf.alias_nb_pages()
    pdf.set_auto_page_break(auto=True,margin=15)
    perso=[]

    pdf.add_page()

    TABLE_COL_NAMES = ("numero_serie","fournisseur","telephone","materiel","prix_achat","quandite","structure","source","total","taxe","taux_tc","Dates")
    mabase = mysql.connector.connect(host="localhost", user="root", password="", database="achat")
    meconnect = mabase.cursor()
    meconnect.execute("select * from tb_achat")
    val=[]
    for row in meconnect:
        val.append(row)
        mabase.close()
    TABLE_DATA = val
    pdf.set_left_margin(2)
    def render_table_header():
        pdf.set_font(style="B")
        for col_name in TABLE_COL_NAMES:
            pdf.cell(17.5,9,col_name,border=1,align='C')
        pdf.ln()
    pdf.set_font("Times",size=8)
    pdf.set_font(style="B")
    pdf.set_left_margin(2)
    render_table_header()
    for _ in range(1):
        for rows in TABLE_DATA:
            if pdf.will_page_break(10):
                pdf.set_left_margin(2)
                render_table_header()
            for h in rows:
                pdf.set_left_margin(2)
                pdf.cell(17.5, 9, f'{h}', border=1, align='C')
            pdf.ln(10)
    pdf.set_font('helvetica','BUI',19)
    pdf.output('materiels.pdf')
    file="materiels.pdf"
    os.popen(file)
    os.startfile(file,"print")
    messagebox.showinfo("succes","Imprimer avec success")                    




def reinitialiser():
    numero.set("")
    fournisseur.set("")
    source.set("")
    Telephone.set("")
    materiel.set("")
    structure.set("")
    prix.set("")
    qte.set("")
    bruite.set("")
    taxes.set("")
    totalNnets.set("")
    date.set("")


def quitter():
    root.quit()

def affiche():
    mabase = mysql.connector.connect(host="localhost", user="root", password="", database="achat")
    meconnect = mabase.cursor()
    meconnect.execute(f"select * from tb_achat where {text_recher_par.get()} like '%{text_recher.get()}%'")
    table.delete(*table.get_children())
    for row in meconnect.fetchall():
        table.insert('', END, value=row)
    mabase.close()
    reinitialiser()

def affiche_tout():
    mabase = mysql.connector.connect(host="localhost", user="root", password="", database="achat")
    meconnect = mabase.cursor()
    meconnect.execute(f"select * from tb_achat")
    table.delete(*table.get_children())
    for row in meconnect.fetchall():
        table.insert('', END, value=row)
    mabase.close()
    reinitialiser()


root = Tk()
root.title("Gestion_Achats")
root.geometry("1358x700+0+0")
root.resizable(False, False)
title = Label(root, text="Gestion Des Achats ", font=("algerian", 20, "bold"), bg="cyan", fg="black")
title.pack(side=TOP, fill=X)

# -------------------variable
bruite = StringVar()
totalNnets = StringVar()
taxes = StringVar()
fournisseur = StringVar()
source = StringVar()
Telephone = IntVar()
materiel = StringVar()
structure = StringVar()
prix = IntVar()
qte = IntVar()
numero = StringVar()
date = StringVar()


def heure():
    heur = strftime("%H:%M:%S")
    lblheure.config(text=heur)
    lblheure.after(1000, heure)


lblheure = Label(root, text="HH:MM:SS", font=("times new roman", 15, "bold"), bg="cyan", fg="black")
lblheure.place(x=0, y=16, width=100, height=20)

heure()

# Fournisseur
Main_Frame = Frame(root, bd=2, relief=GROOVE, bg="white")
Main_Frame.place(x=10, y=60, width=1330, height=620)
fournisseur_frame = LabelFrame(Main_Frame, text="fournisseur", font=("times new roman", 12), bg="#f7f7f7")
fournisseur_frame.place(x=15, y=10, width=250, height=120)

lblTelephone = Label(fournisseur_frame, text="Contact :", font=("times new roman", 12), bg="#f7f7f7")
lblTelephone.grid(row=0, column=0, padx=5, pady=2)

txtTelephone = ttk.Entry(fournisseur_frame, font=("times new roman", 12), textvariable=Telephone, width=12)
txtTelephone.grid(row=0, column=2, padx=5, pady=2)

lblfournisseur = Label(fournisseur_frame, text="fournisseur :", font=("times new roman", 12), bg="#f7f7f7")
lblfournisseur.grid(row=1, column=0, sticky=W, padx=5, pady=2)

txtfournisseur = ttk.Combobox(fournisseur_frame, font=("times new roman", 12), textvariable=fournisseur, width=12)
txtfournisseur.grid(row=1, sticky=W, column=2, padx=5, pady=2)
txtfournisseur['values'] = ['EST Dorothy', 'INTEK SARL', 'EST CAMLOG', 'TEXY SARL', 'EST MOUSSI', 'EST LA PERSEVERENCE']

lblsource_f = Label(fournisseur_frame, text="Source_f :", font=("times new roman", 12), bg="#f7f7f7")
lblsource_f.grid(row=2, column=0, padx=5, pady=2)

txtsource = ttk.Entry(fournisseur_frame, textvariable=source, font=("times new roman", 12), width=12)
txtsource.grid(row=2, sticky=W, column=2, padx=5, pady=2)

# ------Materiel

materielframe = LabelFrame(Main_Frame, text="Materiel", font=("times new roman", 12), bg="#f7f7f7")
materielframe.place(x=280, y=10, width=400, height=120)

lblNumero = Label(materielframe, text="Numero_serie:", font=("times new roman", 11), bg="#f7f7f7")
lblNumero.grid(row=0, column=0, padx=5, pady=2)

txtNumero = ttk.Entry(materielframe, width=11, textvariable=numero, font=("times new roman", 11))
txtNumero.grid(row=0, column=1, padx=5, pady=2)

lblmateriel = Label(materielframe, text="materiel :", font=("times new roman", 11), bg="#f7f7f7")
lblmateriel.grid(row=1, column=0, sticky=W, padx=5, pady=2)

txtmateriel = ttk.Combobox(materielframe, width=11, textvariable=materiel, font=("times new roman", 11))
txtmateriel.grid(row=1, sticky=W, column=1, padx=5, pady=2)
txtmateriel['values'] = ['Ecran HP', 'Souris', 'Clavier HP', 'Cle usb 8GO', 'Cle usb 4GO', 'CD-RW PQT']

lblstructure = Label(materielframe, text="structure_b :", font=("times new roman", 11), bg="#f7f7f7")
lblstructure.grid(row=2, column=0, sticky=W, padx=5, pady=2)

txtstructure = ttk.Entry(materielframe, width=11, textvariable=structure, font=("times new roman", 11))
txtstructure.grid(row=2, sticky=W, column=1, padx=5, pady=2)

lblprix = Label(materielframe, text="Prix :", font=("times new roman", 11), bg="#f7f7f7")
lblprix.grid(row=0, column=2, sticky=W, padx=5, pady=2)

txtprix = ttk.Entry(materielframe, width=8, textvariable=prix, font=("times new roman", 11))
txtprix.grid(row=0, sticky=W, column=3, padx=5, pady=2)

lblqte = Label(materielframe, text="Quantité :", font=("times new roman", 11), bg="#f7f7f7")
lblqte.grid(row=1, column=2, sticky=W, padx=5, pady=2)

txtqte = ttk.Entry(materielframe, width=8, textvariable=qte, font=("times new roman", 11))
txtqte.grid(row=1, sticky=W, column=3, padx=5, pady=2)

lbldate = ttk.Entry(materielframe, text="Date:", textvariable=date, width=8, font=("times new roman", 11))
lbldate.grid(row=2, column=3, sticky=W, padx=5, pady=2)

txtdate = Button(materielframe, cursor="hand2", text="Date", width=10, command=showcalendar,font=("times new roman", 11), bg="blue", fg="white")
txtdate.grid(row=2, sticky=W, column=2, padx=5, pady=2)

# ----recherche ----
# ---- variables ----

recher_par = StringVar()
recher = StringVar()
list_affiche = ['','numero_serie','Dates']

recher_frame = Frame(Main_Frame,bd=2,bg="white")
recher_frame.place(x=730,y=10,width=550,height=100)

lbl_recher = Label(recher_frame,text="Rechercher par", font=("times new roman",16),bg="#f7f7f7",fg="black").place(x=0,y=10)

text_recher_par = ttk.Combobox(recher_frame,values=list_affiche,state='readonly', font=("times new roman",12),width=15)
text_recher_par.place(x=150,y=10)
text_recher_par.current(0)

text_recher = ttk.Entry(recher_frame, font=("times new roman",12),width=15)
text_recher.place(x=310,y=10)

recher_btn = Button(recher_frame,command=affiche,cursor="hand2",text="Rechercher",font=("times new roman",12),bg="blue",fg="white")
recher_btn.place(x=250,y=50)

btn_affiche = Button(recher_frame,command=affiche_tout,cursor="hand2",text="Afficher tout",font=("times new roman",12),bg="blue",fg="white")
btn_affiche.place(x=350,y=50)

# -----------------------------image---------------


#img = ImageTk.PhotoImage(Image.open("USB .ico"))
#lbl_img = Label(image=img)
#lbl_img.place(x=1200,y=90,width=110,height=110)

#imgl = ImageTk.PhotoImage(Image.open("image/souris.ico"))
#lbl_imgl = Label(image=imgl)
#lbl_imgl.place(x=850,y=110,width=130,height=90)

#imga = ImageTk.PhotoImage(Image.open("image/USB Drive.ico"))
#lbl_imga = Label(image=imga)
#lbl_imga.place(x=710,y=110,width=130,height=100)



# ----footer----

l = []

footer = LabelFrame(Main_Frame, text="COÛTS", font=("times new roman", 15), bg="#f7f7f7", fg="black")
footer.place(x=1, y=480, width=1320, height=130)

lbl_totalbruit = Label(footer, text="Total Bruit", bg="#f7f7f7", font=("times new roman", 12))
lbl_totalbruit.grid(row=0, column=0, sticky=W, padx=5, pady=2)

lbl_taxe = Label(footer, text="Taxes", bg="#f7f7f7", font=("times new roman", 12))
lbl_taxe.grid(row=1, column=0, sticky=W, padx=5, pady=2)

lbl_totalnet = Label(footer, text="Total Net", bg="#f7f7f7", font=("times new roman", 12))
lbl_totalnet.grid(row=2, column=0, sticky=W, padx=5, pady=2)

txt_totalbruit = Entry(footer, font=("times new roman", 13), textvariable=bruite, width=15)
txt_totalbruit.grid(row=0, column=1, padx=5, pady=2)

txt_taxe = Entry(footer, font=("times new roman", 13), textvariable=taxes, width=15)
txt_taxe.grid(row=1, column=1, padx=5, pady=2)

txt_totalnet = Entry(footer, font=("times new roman", 13), textvariable=totalNnets, width=15)
txt_totalnet.grid(row=2, column=1, padx=5, pady=2)

btn_frame = Frame(footer, bd=2, bg="#f7f7f7")
btn_frame.place(x=280, y=0)

ajouterPanier = Button(btn_frame, command=ajouter, cursor="hand2", text="ENREGISTRER", width=15, height=2, fg="black",
                       font=("times new roman", 13, "bold"), bg="cyan")
ajouterPanier.grid(row=0, column=1)

"""save = Button(btn_frame,command=sauvegarder,cursor="hand2",text="Sauvegarder",width=15,height=2,fg="black",font=("times new roman",13,"bold"),bg="green")
save.grid(row=1,column=3)"""

imprime = Button(btn_frame, command=imprimer, cursor="hand2", text="Imprimer", width=15, height=2, fg="black",
                 font=("times new roman", 13, "bold"), bg="blue")
imprime.grid(row=0, column=4)

reini = Button(btn_frame, command=reinitialiser, cursor="hand2", text="Reinisialiser", width=15, height=2, fg="black",
               font=("times new roman", 13, "bold"), bg="gray")
reini.grid(row=0, column=5)

quit = Button(btn_frame, command=quitter, cursor="hand2", text="Quitter", width=10, height=2, fg="black",
              font=("times new roman", 13, "bold"), bg="red")
quit.grid(row=0, column=6)

retour = Button(btn_frame, command=Retour, cursor="hand2", text="RETOUR", width=10, height=2, fg="black",
              font=("times new roman", 13, "bold"), bg="orange")
retour.grid(row=0, column=7)

sup = Button(btn_frame, command=supprimer, cursor="hand2", text="SUPPRIMER", width=15, height=2, fg="black",
             font=("times new roman", 13, "bold"), bg="pink")
sup.grid(row=0, column=3)
mod = Button(btn_frame, command=modifier, cursor="hand2", text="MODIFIER", width=15, height=2, fg="black",
             font=("times new roman", 13, "bold"), bg="purple")
mod.grid(row=0, column=2)

table = ttk.Treeview(root, columns=(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12), height=10, show="headings")
# -self.lbl_img = Label(image=self.img)
table.place(x=30, y=210, width=1300, height=330)

# ENTETE
table.heading(1, text="NUMERO_SERIE")
table.heading(2, text="FOURNISSEUR")
table.heading(3, text="TELEPHONE")
table.heading(4, text="MATERIEL")
table.heading(5, text="PRIX")
table.heading(6, text="QUANDITE")
table.heading(7, text="SOURCE_F")
table.heading(8, text="STRUCTURE_B")
table.heading(9, text="TOTAL")
table.heading(10, text="TAXE")
table.heading(11, text="TTC")
table.heading(12, text="DATE")
# definition des dimensions
table.column(1, width=50)
table.column(2, width=50)
table.column(3, width=50)
table.column(4, width=50)
table.column(5, width=20)
table.column(6, width=10)
table.column(7, width=30)
table.column(8, width=30)
table.column(9, width=20)
table.column(10, width=20)
table.column(11, width=20)
table.column(12, width=10)

# --------------------------------------INFORMATION DE LA table----------------------------------------------------------

mabase = mysql.connector.connect(host="localhost", user="root", password="", database="achat")
meconnect = mabase.cursor()
meconnect.execute("select*from tb_achat")
for row in meconnect:
    table.insert('', END, value=row)
mabase.close()

table.bind('<ButtonRelease-1>', select)
root.mainloop()