000100*& DOS 01
000200*01 APPOINTMENT-LOA-SEGMENT-UPDATE-AREA.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* ENH905   7962  2009  LICENSES AND APPOINTMENTS                 *
000900*================================================================*
001000   03  RECORD-TYPE                        PIC X(8).
001100       88  APPTLOA-TYPE-RECORD            VALUE 'APPTLOA'.
001200   03  OLD-APPTLOA-SEGMENT-KEY.
001300       05  OLD-MSTR-COMPANY-CODE    PIC X(3).
001400       05  OLD-MSTR-AGENT-ID        PIC X(10).
001500       05  OLD-STATE-CODE           PIC X(3).
001600       05  OLD-STATUTORY-COMPANY-CODE
001700                                    PIC X(3).
001800       05  OLD-APPOINTMENT-TYPE     PIC X.
001900           88  OLD-FIRM-APPT        VALUE 'F'.
002000           88  OLD-SUBSIDIARY-APPT  VALUE 'S'.
002100           88  OLD-INDIVIDUAL-APPT  VALUE 'I'.
002200           88  OLD-INDIVIDUAL-BROKER-APPT
002300                                    VALUE 'B' .
002400           88  OLD-CORPORATE-BROKER-APPT
002500                                    VALUE 'C'.
002600           88  OLD-INDIVIDUAL-GA-APPT
002700                                    VALUE 'G'.
002800           88  OLD-CORPORATE-GA-APPT
002900                                    VALUE 'H'.
003000       05  OLD-ALOA-CODE            PIC X(3).
003100       05  OLD-ALOA-TERMINATION-DATE.
003200           10  OLD-ALOA-TERM-YYYY   PIC 9(4).
003300           10  OLD-ALOA-TERM-MM     PIC 9(2).
003400           10  OLD-ALOA-TERM-DD     PIC 9(2).
003500       05  OLD-ALOA-TERMINATION-DATE-R REDEFINES
003600           OLD-ALOA-TERMINATION-DATE
003700                                    PIC 9(8).
003800   03  APPTLOA-RECORD.          COPY CIUAOAOA.
