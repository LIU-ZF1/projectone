create table classinfo
(
    id          int auto_increment
        primary key,
    class_id    int          not null,
    classname   varchar(20)  null,
    classremark varchar(100) null,
    classstatus varchar(2)   null
);

create table startflag
(
    id         int auto_increment
        primary key,
    taskinfoid int      not null,
    flag       int      null,
    time       datetime null
)
    collate = utf8mb3_unicode_ci;

create table stuinfo
(
    id          int auto_increment
        primary key,
    stu_id      varchar(12)  not null,
    name        varchar(60)  null,
    classinfoid int          not null,
    ip          varchar(20)  null,
    port        int          null,
    linkstatus  int          null,
    pictureurl  varchar(100) null
);

create table subjectinfo
(
    id            int auto_increment
        primary key,
    classinfoid   int         not null,
    subjectname   varchar(20) null,
    subjectremark varchar(20) null
);

create table taskinfo
(
    id            int auto_increment
        primary key,
    subjectinfoid int          null,
    teacherinfoid int          null,
    taskremark    varchar(200) null,
    taskstatus    varchar(2)   null,
    taskname      varchar(30)  not null
)
    collate = utf8mb3_unicode_ci;

create table taskstatuschange
(
    id            int auto_increment
        primary key,
    stuinfoid     int          not null,
    taskinfoid    int          not null,
    stepno        int          not null,
    stepname      varchar(100) null,
    steppercent   int          null,
    toScores      int          null,
    time          datetime     null,
    step_continue int          null,
    constraint unique_index
        unique (stuinfoid, taskinfoid, stepno)
);

create table taskstepinfo
(
    id             int auto_increment
        primary key,
    taskinfoid     int          not null,
    stepno         int          not null,
    stepname       varchar(100) null,
    steporderstr   varchar(100) null,
    stepresultkeys varchar(40)  null,
    steppercent    int          null,
    toScores       int          null
);

create table teacherinfo
(
    id         int auto_increment
        primary key,
    name       varchar(20)  null,
    passwd     varchar(20)  null,
    pictureurl varchar(100) null
);

