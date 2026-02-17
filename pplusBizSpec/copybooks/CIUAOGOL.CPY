000100*& DOS 01
000200*01  GOAL RECORD.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000710* ENH906   7962  2009  GOALS AND ACHIEVEMENTS                    *
000800*================================================================*
000900     05  GOAL-KEY.
001000         10    COMPANY-CODE               PIC X(03).
001100         10    GOAL-TYPE                  PIC X(10).
001200         10    GOAL-LEVEL                 PIC X(02).
001300         10    MSTR-AGENT-ID              PIC X(10).
001400         10    AGENT-ID                   PIC X(10).
001500         10    AGENT-PROFILE              PIC X(03).
001600         10    AGENCY-ID                  PIC X(06).
001700         10    TARGET-DATE.
001800               15  TARGET-DATE-YYYY       PIC 9(04).
001900               15  TARGET-DATE-MM         PIC 9(02).
002000               15  TARGET-DATE-DD         PIC 9(02).
002100         10    TARGET-DATE-R REDEFINES
002200               TARGET-DATE                PIC 9(08).
002300     05  GOAL-INFORMATION.
002400         10    BEGIN-DATE.
002500               15  BEGIN-DATE-YYYY        PIC 9(04).
002600               15  BEGIN-DATE-MM          PIC 9(02).
002700               15  BEGIN-DATE-DD          PIC 9(02).
002800         10    BEGIN-DATE-R REDEFINES
002900               BEGIN-DATE                 PIC 9(08).
003000         10    GOAL-AMOUNT                PIC S9(9)V99.
003100         10    ACTUAL-AMOUNT              PIC S9(9)V99.
003200         10    STATUS-DATE.
003300               15  STATUS-DATE-YYYY       PIC 9(04).
003400               15  STATUS-DATE-MM         PIC 9(02).
003500               15  STATUS-DATE-DD         PIC 9(02).
003600         10    STATUS-DATE-R REDEFINES
003700               STATUS-DATE                PIC 9(08).
003800         10    ACHIEVEMENT-DATE.
003900               15  ACHIEVEMENT-DATE-YYYY  PIC 9(04).
004000               15  ACHIEVEMENT-DATE-MM    PIC 9(02).
004100               15  ACHIEVEMENT-DATE-DD    PIC 9(02).
004200         10    ACHIEVEMENT-DATE-R REDEFINES
004300               ACHIEVEMENT-DATE           PIC 9(08).
004400         10    LAST-CHANGE-OPERATOR       PIC X(08).
004500         10    LAST-CHANGE-DATE.
004600               15  LAST-CHANGE-DATE-YYYY  PIC 9(04).
004700               15  LAST-CHANGE-DATE-MM    PIC 9(02).
004800               15  LAST-CHANGE-DATE-DD    PIC 9(02).
004900         10    LAST-CHANGE-DATE-R REDEFINES
005000               LAST-CHANGE-DATE           PIC 9(08).
005100         10    TIME-STAMP                 PIC X(26).
