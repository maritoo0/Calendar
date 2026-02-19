# Calendar
https://drive.google.com/drive/folders/17opfZLupX4TzNFfrZ-37s8x4nuttouYL?usp=drive_link


Windows PowerShell
Copyright (C) Microsoft Corporation. Todos los derechos reservados.

Instale la versión más reciente de PowerShell para obtener nuevas características y mejoras. https://aka.ms/PSWindows

PS C:\Users\pc\Desktop> git clone https://github.com/maritoo0/Calendar.git
Cloning into 'Calendar'...
remote: Enumerating objects: 32, done.
remote: Counting objects: 100% (32/32), done.
remote: Compressing objects: 100% (24/24), done.
remote: Total 32 (delta 6), reused 22 (delta 2), pack-reused 0 (from 0)
Receiving objects: 100% (32/32), 5.79 KiB | 246.00 KiB/s, done.
Resolving deltas: 100% (6/6), done.
PS C:\Users\pc\Desktop> cd .\Calendar
PS C:\Users\pc\Desktop\Calendar> git status
On branch main
Your branch is up to date with 'origin/main'.

Untracked files:
  (use "git add <file>..." to include in what will be committed)
        .classpath
        .gitignore
        .project
        src/

nothing added to commit but untracked files present (use "git add" to track)
PS C:\Users\pc\Desktop\Calendar> git add .
warning: in the working copy of '.gitignore', LF will be replaced by CRLF the next time Git touches it
PS C:\Users\pc\Desktop\Calendar> git commit -m "gracias victor"
[main 5beb1df] gracias victor
 5 files changed, 37 insertions(+)
 create mode 100644 .classpath
 create mode 100644 .gitignore
 create mode 100644 .project
 create mode 100644 src/calendar/Day.java
 create mode 100644 src/module-info.java
PS C:\Users\pc\Desktop\Calendar> git push origin main
Enumerating objects: 10, done.
Counting objects: 100% (10/10), done.
Delta compression using up to 12 threads
Compressing objects: 100% (5/5), done.
Writing objects: 100% (9/9), 950 bytes | 190.00 KiB/s, done.
Total 9 (delta 0), reused 1 (delta 0), pack-reused 0 (from 0)
To https://github.com/maritoo0/Calendar.git
   d32876d..5beb1df  main -> main
PS C:\Users\pc\Desktop\Calendar>
