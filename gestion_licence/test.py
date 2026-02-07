from tkinter import*
import webbrowser

def open_graven_channel():
    webbrowser.open_new("http://youtube.com/gravenilvectuto")

#creer une pemiere fenetre
window = Tk()
window.title("exercie en python")
window.geometry("1080x720")
window.minsize(480, 360)
window.iconbitmap("DMC4.ico")
window.config(background='#41B77F')

#ajout des frames
frame = Frame(window, bg='#41B77F')
#body et ajout des textes

label_title=Label(window, text="Bienvenue sur l'application", font=("courrier",30),bg='#41B77F',fg='white')
label_title.pack()

label_title=Label(frame, text="Bien", font=("courrier",30),bg='#41B77F',fg='white')
label_title.pack()

yt_button=Button(frame,text="VALIDER",font=("courrier",15),bg='white',fg='#41B77F' )
yt_button.pack()
#utilisation du frame
frame.pack(expand=YES)
window.mainloop()