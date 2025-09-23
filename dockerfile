FROM openjdk:21

WORKDIR /usrapp/bin

ENV PORT=6000

COPY /target/classes /usrapp/bin/classes
COPY /target/dependency /usrapp/bin/dependency
 COPY src/main/resources/ /usrapp/bin/classes/

CMD ["java","-cp","./classes:./dependency/*","co.edu.escuelaing.real_state_management.RealStateManagementApplication"]