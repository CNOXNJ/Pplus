      *& DOS 01
000200*01  NOTEPAD-RECORD.
      *================================================================*
      *                  COPYBOOK MODIFICATIONS                        *
      *================================================================*
      *  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
      * -------- ----- ----  ------------------------------------------*
      * ENH1.5   KLP  10/02  DATA INTEGRITY                            *
      *                                                                *
      *================================================================*

001300     05  NOTEPAD-KEY.
001400         10  COMPANY-CODE                        PIC X(03).
001500         10  AGENCY-NUMBER                       PIC X(06).
001600         10  AGENT-ID                            PIC X(10).
001700         10  NOTE-TYPE                           PIC X(04).
001900     05  ORIGINAL-OPERID                         PIC X(08).
002000     05  ORIGINAL-DATE.
002100         10  ORIGINAL-YYYY                       PIC 9(04).
002200         10  ORIGINAL-MM                         PIC 9(02).
002300         10  ORIGINAL-DD                         PIC 9(02).
002400     05  ORIGINAL-DATE-R
002500         REDEFINES ORIGINAL-DATE                 PIC 9(08).
002600     05  CHANGED-OPERID                          PIC X(08).
002700     05  CHANGED-DATE.
002800         10  CHANGED-YYYY                        PIC 9(04).
002900         10  CHANGED-MM                          PIC 9(02).
003000         10  CHANGED-DD                          PIC 9(02).
003100     05  CHANGED-DATE-R
003200         REDEFINES CHANGED-DATE                  PIC 9(08).
003500     05  NOTEPAD-LAST-PAGE                       PIC 9(02).
003300     05  NOTEPAD-DATA OCCURS 20 TIMES.
001800         10  PAGE-NUMBER                         PIC 9(02).
003000         10  TEXT-AREA                           PIC X(950).
           05  TIME-STAMP                              PIC X(26).       ENH1.5
003600*    05  FILLER                                  PIC X(43).       ENH1.5
           05  FILLER                                  PIC X(17).       ENH1.5
