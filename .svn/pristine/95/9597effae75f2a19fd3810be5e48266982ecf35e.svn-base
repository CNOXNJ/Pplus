000100*& DOS 01
000200*01  AGENT-MASS-CHANGE-TRANS.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* SPR667 CT07962 6/04  PUT COMP-3 FIELDS UNDER GROUP ITEMS FOR   * REL2.4
000900*                      MID-TIER FUNCTIONALITY                    * REL2.4
000910* PP0810 Z001923 02/08 MODIFIED TO INCLUDE THE ACTION-IND TO BE  * PP0810
000920*                      USED AT THE FRONT END                     * PP0810
001000*================================================================*
001200     05  COMMON-DATA-AREA.
001300         10  RDW-LENGTH                        PIC S9(04) COMP.
001400         10  FILLER                            PIC  X(02).
001500         10  TRX-COMMON-AREA-KEY.
001600             15  COMPANY-CODE                  PIC  X(03).
001700             15  POLICY-NUMBER                 PIC  X(15).
001800             15  AGENT-ID                      PIC  X(10).
001900             15  AGENT-PROFILE                 PIC  X(03).
002000             15  TRX-CODE                      PIC  X(04).
002100                 88  MASS-AGENT-CHG                  VALUE 'CPM '.
002200             15  EFFECTIVE-DATE.
002300                 20  EFFECTIVE-YYYY            PIC  9(04).
002400                 20  EFFECTIVE-MM              PIC  9(02).
002500                 20  EFFECTIVE-DD              PIC  9(02).
002600             15  ONLINE-DATE-TIME-STAMP.
002700                 20  DATE-PROCESSED            PIC  9(07) COMP-3.
002800                 20  TIME-PROCESSED            PIC  9(07) COMP-3.
002900             15  GROUP-PROCESS-INDICATOR       PIC  X(01).
002910                 88  CLIENT-LEVEL              VALUE 'C' 'G'.
002911                 88  GROUP-PLAN-LEVEL          VALUE 'G'.
002920                 88  POLICY-LEVEL              VALUE 'P'.
002930             15  FILLER                        PIC  X(10).
003000         10  HEADER-INFO.
003100             15  ORIGINATOR-INFO.
003200                 20  OPER-ID                   PIC  X(04).
003300                 20  TERM-ID                   PIC  X(04).
003400                 20  ORIGINATOR-CODE           PIC  X(08).
003500             15  ONLINE-DELETED-REVISED-IND    PIC  X(01).
003600                 88  DELETED-TRANSACTION  VALUE 'D'.
003700                 88  REVISED-TRANSACTION  VALUE 'R'.
003800             15  SORT-CLASS-CODE               PIC  9(01).
003900             15  SORT-SEQUENCE                 PIC  9(03).
004000             15  SORT-DATE.
004100                 20  SORT-YYYY                 PIC  9(04).
004200                 20  SORT-MM                   PIC  9(02).
004300                 20  SORT-DD                   PIC  9(02).
004400             15  FILE-CODE-X.
004410                 20  FILE-CODE                 PIC S9(5) COMP-3.
004500             15  PROCESS-DATE.
004600                 20  PROCESS-YYYY              PIC  9(04).
004700                 20  PROCESS-MM                PIC  9(02).
004800                 20  PROCESS-DD                PIC  9(02).
004900             15  SYSTEM-SOURCE-CODE            PIC  X(02).
005000                 88  ONLINE-TRX           VALUE 'OL'.
005100             15  REVERSAL-CODE                 PIC X(01).
005200                 88  REVERSAL-TRX         VALUE 'R'.
005300             15  REVERSAL-DATE.
005400                 20  REVERSAL-YYYY             PIC  9(04).
005500                 20  REVERSAL-MM               PIC  9(02).
005600                 20  REVERSAL-DD               PIC  9(02).
005700             15  REVERSAL-FILE-CODE-X.
005710                 20  REVERSAL-FILE-CODE        PIC S9(5) COMP-3.
005800             15  SOURCE-OF-TRX-CODE            PIC  X.
005900                 88  INTERNAL-REVERSAL    VALUE '1'.
006000                 88  EXTERNAL-TRX         VALUE '2'.
006100                 88  INTERNAL-TRX         VALUE '3'.
006200                 88  REAPPLY-TRX          VALUE '4'.
006300             15  TRX-AMOUNT-X.
006310                 20  TRX-AMOUNT               PIC S9(9)V99 COMP-3.
006400             15  ADMIN-SEQUENCE-NO-X.
006410                 20  ADMIN-SEQUENCE-NO         PIC S9(11) COMP-3.
006500             15  COVERAGE-SEQUENCE-NO          PIC XX.
006600             15  EXPLODE-INDICATOR             PIC X.
006700             15  PRODUCT-CODE                  PIC XX.
006701                 88  ANNUITY-PRODUCT        VALUE 'A1' 'A2' 'A3'
006702                                                  'A4'.
006703                 88  ISWL-PRODUCT           VALUE 'I1' 'I2'.
006704                 88  TRAD-PRODUCT           VALUE 'T1' 'T2'.
006705                 88  UL-PRODUCT             VALUE 'U1' 'U2'.
006706                 88  COMMISSION-PRODUCT     VALUE 'C1'.
006707             15  FILLER                        PIC X(5).
006710             15  CLIENT-CONTROL-NUMBER.
006720                 20 SYSTEM-DATE.
006730                    25  SYSTEM-YEAR            PIC 9(2).
006740                    25  SYSTEM-MONTH           PIC 9(2).
006750                    25  SYSTEM-DAY             PIC 9(2).
006760                 20 HOUR-AND-MINUTE            PIC 9(4).
006770                 20 INTERN-EXTERN-IND          PIC X.
006780                    88  EXTERNAL-EXPL-TRX      VALUE 'E'.
006790                    88  INTERNAL-EXPL-TRX      VALUE 'I'.
006791                 20 BATCH-CODE                 PIC XX.
006792                    88  BASE-SYSTEM-BATCH    VALUE '01' THRU '99'.
006793                 20  SEQUENCE-NO                PIC 9(5).
006794             15  CLIENT-ID-NUMBER               PIC X(15).
006795             15  ADMN-POST-NUMBER              PIC X(12).
006796*            15  FILLER                        PIC X(55).          PP0810
006797             15  PPLUS-TRX-COMMON-FETCH-DATA.                      PP0810
006798                 20 ORIG-EFFECTIVE-DATE        PIC 9(08).          PP0810
006799                 20 RECORD-TYPE                PIC X(01).          PP0810
006800                 20 ACTION-IND                 PIC X(01).          PP0810
006801                 20 HISTORY-PROCESS-DATE       PIC 9(08).          PP0810
006802                 20 PPLUS-FUTURE-USE           PIC X(37).          PP0810
006810             15  ERROR-AREA.
006900                 20  ERROR-CODE                PIC  X(04)
007000                                               OCCURS 10 TIMES.
007010
007011
007012         10  FUND-NUMBER                       PIC X(03).
007013         10  FILLER                            PIC X(38).
007014
007015
007020     05  BROKER-DEALER-INFO.
007030         10  TRADE-PARTNER-ID-NUM              PIC X(20).
007040         10  CLEARINGHOUSE-NAME                PIC X(30).
007050         10  TRADE-PARTNER-CTL-NUM             PIC X(30).
007060         10  CLEARINGHOUSE-CTL-NUM             PIC X(30).
007070         10  DISTRIB-CUST-ACCT-NUM             PIC X(30).
007080         10  DISTRIB-TRX-ID-NUM                PIC X(30).
007090         10  APPLICATION-CTL-NUM               PIC X(20).
007091         10  FILLER-FUTURE-USE                 PIC X(68).
007100     05  TRANSACTION-INFORMATION.
007200         10  SELECTION-INFORMATION.
007201             15  AGENT-ROLE-CODE               PIC X(02).
007202             15  AGENT-ID                      PIC X(10).
007203             15  AGENT-PROFILE                 PIC X(03).
007204             15  SERVICING-AGENT               PIC X(10).
007205             15  SERVICING-AGENCY              PIC X(06).
007206             15  POLICY-STATUS                 PIC X(01).
007207                88  VALID-POLICY-STATUS  VALUE ' ' 'A' 'T'.
007208             15  PRODUCT-CODE                  PIC X(02).
007209             15  COVERAGE-PLAN-CODE            PIC X(06).
007210             15  ISSUE-STATE                   PIC X(03).
007211             15  POLICY-FROM-NUMBER            PIC X(15).
007212             15  POLICY-THRU-NUMBER            PIC X(15).
007213             15  POLICY-FROM-DATE.
007214                 20  POLICY-FROM-MM            PIC 9(02).
007215                 20  POLICY-FROM-DD            PIC 9(02).
007216                 20  POLICY-FROM-YYYY          PIC 9(04).
007217             15  POLICY-THRU-DATE.
007218                 20  POLICY-THRU-MM            PIC 9(02).
007300                 20  POLICY-THRU-DD            PIC 9(02).
007400                 20  POLICY-THRU-YYYY          PIC 9(04).
008300         10  OLD-AGENT-NUMBER.
008400             15  OLD-AGENT-ID                  PIC X(10).
008500             15  OLD-AGENT-PROFILE             PIC X(03).
008700         10  NEW-AGENT-NUMBER.
008800             15  NEW-AGENT-ID                  PIC X(10).
008900             15  NEW-AGENT-PROFILE             PIC X(03).
008910         10  OLD-AGENT-NAME                    PIC X(05).
008920         10  NEW-AGENT-NAME                    PIC X(05).
008930         10  OLD-HIERARCHY-LEVEL               PIC X(02).
008931             88  WRITING-AGENT-CHANGE  VALUE '01'.
008940         10  NEW-HIERARCHY-LEVEL               PIC X(02).
009000         10  OLD-SERVICING-AGENT-ID            PIC X(10).
009001         10  NEW-SERVICING-AGENT-ID            PIC X(10).
009002         10  OLD-SERVICING-AGENCY              PIC X(06).
009010         10  NEW-SERVICING-AGENCY              PIC X(06).
009020         10  REPLACEMENT-HIER-IND              PIC X(01).
009030             88  VALID-HIER-IND  VALUE ' ' 'N' 'Y'.
009040         10  PROCESS-DATE.
009050             15  PROCESS-YYYY                  PIC  9(04).
009060             15  PROCESS-MM                    PIC  9(02).
009070             15  PROCESS-DD                    PIC  9(02).
009080         10  CPM-COUNTER                       PIC  9(04).
009100         10  COMMENT                           PIC X(50).
009200         10  FILLER                            PIC X(50).
