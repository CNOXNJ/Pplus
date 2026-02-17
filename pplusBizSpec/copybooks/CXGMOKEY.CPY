000100*& DOS 01
000200*================================================================*
000300*                  COPYBOOK MODIFICATIONS                        *
000400*================================================================*
000500*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000600* -------- ----- ----  ------------------------------------------*
      * ENH905   7962  2009  LICENSES AND APPOINTMENTS                 *
      * ENH906   7962  2009  GOALS AND ACHIEVEMENTS                    *
000800*================================================================*
001500     05  PPLUS-KEY-FIELD-AREA.
001600         10  COMPANY-CODE                 PIC X(3).
001700         10  MASTER-ID                    PIC X(15).
004600         10  AGENCY-ID                    PIC X(6).
004700         10  AGENT-ID                     PIC X(10).
005400         10  AGENT-PROFILE                PIC X(03).
005410         10  STAT-COMP-CODE               PIC X(03).
005420         10  PPLUS-DATE-KEY               PIC 9(08).
005430         10  PPLUS-POL-NUM                PIC X(15).
005440         10  PRODUCER-GRP                 PIC X(02).
005450         10  PAYEE-TAX-ID                 PIC X(15).
005460         10  PAYEE-SUFIX                  PIC X(01).
005500         10  CONTRACT-TYPE                PIC X(06).
005600         10  STATE-CODE                   PIC X(03).
005700         10  LICENSE-TYPE                 PIC X(01).
005800         10  LICENSE-NUMBER               PIC X(15).
005900         10  PPLUS-PAY-FREQUENCY          PIC XX.
006000         10  PPLUS-DC-WRITING-AGENT       PIC X(10).
006100         10  WRITING-AGENT-PROFILE        PIC X(03).
022620         10  TRANSL-NUMBER                PIC X(10).
022621         10  PPLUS-TERM-DATE              PIC 9(8).
022622         10  ADDRESS-ID                   PIC X(10).
022623         10  ADDRESS-RECORD-TYPE          PIC 9(2).
022624         10  ADDRESS-TYPE                 PIC 9(2).
022625         10  MASTER-AGENT-ID              PIC X(10).
022626         10  PLAN-CODE                    PIC X(06).
022627         10  HISTORY-COMPANY-CODE         PIC X(3).
022628         10  HISTORY-POLICY-NUMBER        PIC X(15).
022629         10  HISTORY-AGENT-ID             PIC X(10).
022630         10  POLICY-FILE-CODE             PIC 9(05).
022631         10  PROCESS-DATE                 PIC 9(08).
022632         10  FUNCTION-TYPE                PIC X.
022633         10  COVERAGE-SEQUENCE-NO         PIC XX.
022634         10  DC-TRX                       PIC X(4).
022635         10  PPLUS-POL-HIST-TRX REDEFINES DC-TRX.
022636             15  FILLER                   PIC X(4).
022637         10  START-DATE                   PIC 9(08).
022638         10  END-DATE                     PIC 9(08).
022640         10  DB2-TIME-STAMP               PIC X(26).
022650         10  PPLUS-APPT-TYPE              PIC X.
022651         10  AGENT-FILE-CODE              PIC 9(09).
022652         10  TRANS-ID                     PIC X(04).
022653         10  HIERARCHY-LEVEL              PIC 9(2).
022654         10  NOTE-TYPE                    PIC X(4).
022655         10  PLAN-ID                      PIC X(15).
022700         10  AGENT-TYPE                   PIC X(1).
022800         10  DATE-TIME.
022900             15  FETCH-DATE               PIC 9(7).
023000             15  FETCH-TIME               PIC 9(7).
023100         10  GROUP-PROCESS-IND            PIC X(1).
023200         10  RECORD-TYPE                  PIC X(1).
023300         10  ORIG-EFFECTIVE-DATE          PIC 9(8).
023400         10  HISTORY-PROCESS-DATE         PIC 9(08).
023500         10  ROLE-CODE                    PIC X(2).
023600         10  SIGNING-AGENT                PIC X(10).
023700         10  EFFECTIVE-DATE               PIC 9(08).
023800         10  ENTERED-NAME                 PIC X(80).
023900         10  ENTERED-FIRST-NAME           PIC X(25).
024000         10  ENTERED-RECORD-TYPE          PIC X.
024100         10  ALFA-NAME-KEY                PIC X(80).
024200         10  ERROR-CODE                   PIC X(4).
024300         10  GROUP-PROC-IND               PIC X(01).
024400         10  DATE-PROCESSED               PIC 9(7) COMP-3.
024500         10  TIME-PROCESSED               PIC 9(7) COMP-3.
024600         10  ORIGINATOR-CODE              PIC X(08).
024700         10  DELETED-REVISED-IND          PIC X(01).
024800         10  MORE-INDICATOR               PIC X.
024900         10  PREVIOUS-INDICATOR           PIC X.
025000         10  NEXT-INQUIRY-RETRIEVAL-KEY   PIC X(100).
               10  PAY-HOLD-INDICATOR           PIC X.                   ENH905
               10  GOAL-LEVEL                   PIC X(2).                ENH906
025100         10  FILLER                       PIC X(98).
