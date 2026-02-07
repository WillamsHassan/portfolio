from tkinter import*
import string
from random import randint, choice

def generate_password():
    password_min=6
    password_max=12
    all_chars=string.ascii_letters + string.punctuation + string.digits

    password= "".join(choice(all_chars)for x in range(randint(password_min, password_max)))
    password_entry.delete(0, END)
    password_entry.insert(0,password)
        


window = Tk()
window.title("Génération du password")
window.geometry("1080x720")
window.minsize(480, 360)
window.iconbitmap("DMC4.ico")
window.config(background='#4065A4')

#creation du frame principale

frame= Frame(window, bg='#4065A4')


#creation d'image
width=300
height=300
image=PhotoImage(file="pass.png").zoom(35).subsample(32)
canvas = Canvas(frame, width=width, height=height,bg='#4065A4', bd=0, highlightthickness=0)
canvas.create_image(width/2,height/2, image=image)
canvas.grid(row=0,column=0,sticky=W)

right_frame = Frame(frame, bg='#4065A4')

label_title = Label(right_frame, text="Mot de passe", font=("Helvetica",20), bg="#4065A4",fg="white")
label_title.pack()


password_entry = Entry(right_frame,  font=("Helvetica",20), bg="#4065A4",fg="white")
password_entry.pack()

generate_password = Button(right_frame, text="Générate", font=("Helvetica",20), bg="#4065A4",fg="white", command=generate_password)
generate_password.pack(fill=X)


right_frame.grid(row=0, column=1,sticky=W)
#affichage du frame
frame.pack(expand=YES)


#creation d'un menu

menu_bar = Menu(window)
fill_menu = Menu(menu_bar, tearoff=0)
fill_menu.add_command(label="nouveau",command=generate_password)
fill_menu.add_command(label="Ajouter")
fill_menu.add_command(label="Quitter",command=window.quit)
menu_bar.add_cascade(label="Fichier", menu=fill_menu)

window.config(menu=menu_bar)



window.mainloop()
