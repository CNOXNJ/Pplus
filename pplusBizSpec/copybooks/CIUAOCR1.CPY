000100*& DOS 01
000200*01  COMPANY-PARAMETER-RECORD.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800*  ENH1.5  KLP   10/02 DATA INTEGRITY                            *
000900* ENH669 CT04962 2/07  ADD TEMPLATE FUNCTIONALITY; PAY FREQUENCY *
001000* ENH737 CT07962 06/04 DISTRIBUTION TABLES, ADDITIONAL ACCOUNTS  *
001100*                      AND ACCOUNT POSTING PROCESS.              *
001110* ENH688 KRSINIV 02/05 ASSIGNEE PROCESS                          *
      * ENH953 CT07962 03/09 DATAMART                                  *
      * ENH905 CT07962 03/09 LICENSES AND APPOINTMENTS                 *
      * MOD019   MDR   08/04 ADD MIN EFT AMOUNT                        *
      * MOD078 RMARTI14 08/04 CONSECO MOD - TAXABLE INCOME ON ADVANCES *
001200*================================================================*
001300     05  COMPANY-PARAMETER-KEY.
001400         10  COMPANY-CODE                PIC X(3).
001700     05  COMPANY-NAME-ADDRESS.
001800         10  COMPANY-NAME                PIC X(80).
002100         10  ADDRESS1                    PIC X(35).
002110         10  ADDRESS2                    PIC X(35).
002120         10  ADDRESS3                    PIC X(35).
002130         10  ADDRESS4                    PIC X(35).
002140         10  ADDRESS5                    PIC X(35).
002141         10  CITY-STATE  REDEFINES ADDRESS5.
002142             15  CITY-CODE               PIC X(30).
002500             15  STATE-CODE              PIC X(3).
002501             15  FILLER                  PIC X(2).
002510         10  ZIP-CODE.
002600             15  ZIP-CODE-PREF           PIC X(05).
002610             15  ZIP-CODE-SUFF           PIC X(04).
002611             15  FILLER                  PIC X(06).
002700         10  COUNTRY-CODE                PIC X(2).
002800         10  COMPANY-TAX-ID              PIC X(15).
002810         10  COMPANY-TAX-IND             PIC X(01).
003400     05  HOME-OFFICE-AGENT-NUMBER.
003500         10  HOME-OFFICE-AGENT-ID        PIC X(10).
003700         10  HOME-OFFICE-AGENT-PROFILE   PIC X(03).
003800     05  HOME-OFFICE-REVR-NUMBER.
003900         10  HOME-OFFICE-REVR-AGENT      PIC X(10).
004100         10  HOME-OFFICE-REVR-PROFILE    PIC X(03).
004200     05  HOME-OFFICE-REVR-LEVEL          PIC 9(02).
006000     05  MINIMUM-CHECK-AMOUNT            PIC S9(9)V99 COMP-3.
006010     05  MAXIMUM-ADVANCE-AMOUNT          PIC S9(9)V99 COMP-3.
006011     05  SUBMIT-RECOUPMENT-DAYS-ANNUITY  PIC S9(03)  COMP-3.
006012     05  SUBMIT-RECOUPMENT-DAYS-LIFE     PIC S9(03)  COMP-3.
006013     05  ISSUE-RECOUPMENT-DAYS-ANNUITY   PIC S9(03)  COMP-3.
006014     05  ISSUE-RECOUPMENT-DAYS-LIFE      PIC S9(03)  COMP-3.
006015     05  INCREASE-RECOUPMENT-DAYS        PIC S9(03)  COMP-3.
006016     05  RECOUPMENT-DATE-CALC-INDICATOR  PIC X.
006017         88  USE-PROCESS-DATE              VALUE 'P'.
006018         88  USE-EFFECTIVE-DATE            VALUE 'E'.
006022     05  AGENT-VERIFY-DATE-USAGE-CODE    PIC X(01).
006030         88  VERIFY-USING-APP-SIGNED-DATE  VALUE 'A'.
006040         88  VERIFY-USING-POLICY-EFF-DATE  VALUE 'P'.
006050     05  HISTORY-DESIRED-IND             PIC X(01).
006060         88  HISTORY-DESIRED               VALUE 'Y'.
006070         88  HISTORY-NOT-NEEDED            VALUE 'N'.
006080     05  RETAINED-JOURNAL-INDICATOR      PIC X(01).
006090         88  RETAINED-TRX-JOURNALIZED      VALUE 'N'.
006100         88  RETAINED-TRX-NON-JOURNALIZED  VALUE 'Y'.
006200     05  LAST-CHANGE-DATE.
006300         10  LAST-CHANGE-YYYY            PIC 9(4).
006400         10  LAST-CHANGE-MM              PIC 99.
006500         10  LAST-CHANGE-DD              PIC 99.
006501     05   LAST-CHANGE-DATE-R  REDEFINES LAST-CHANGE-DATE
006502                                         PIC 9(08).
006510     05  LAST-CHANGE-OPERATOR            PIC X(08).
006600     05  PREM-LIC-VALIDATE-IND           PIC X.
006700         88  VALID-PREM-LIC-VALUES    VALUE  ' ' 'A' 'E'
006800                                             'N' 'P' 'Y'.
006900         88  VAL-ALL-PREM-AND-ADV     VALUE  'Y'.
007000         88  VAL-ALL-PREM-ONLY        VALUE  'P'.
007100         88  VAL-EQUIT-AND-ADV        VALUE  'A'.
007200         88  VAL-EQUIT-ONLY           VALUE  'E'.
007300         88  VALIDATE-EQUITABLE       VALUE  'E' 'Y'.
007400         88  VALIDATE-ADVANCES        VALUE  'A' 'Y'.
007500         88  NO-VALIDATION            VALUE  ' ' 'N'.
007600     05  TIME-STAMP                      PIC X(26).               ENH1.5
007700     05  EXP-PAY-PROC-IND                PIC X.                   ENH669
007800         88  VALID-EXP-PAY-VALUES     VALUES 'Y' 'N'.             ENH669
007900         88  EXPANDED-PAY-PROCESSING  VALUE 'Y'.                  ENH669
008000         88  BASE-PAY-PROCESSING      VALUE 'N'.                  ENH669
008100*    05  FILLER                          PIC X(38).               ENH1.5
008200     05  AGENT-DISTRIB-DATE-USAGE-CODE   PIC X(01).               ENH737
008300         88  DISTRIB-USING-APP-SIGNED-DATE                        ENH737
008400                                      VALUE 'A'.                  ENH737
008500         88  DISTRIB-USING-POLICY-EFF-DATE                        ENH737
008600                                      VALUE 'P'.                  ENH737
008700     05  HOME-OFFICE-ACCOUNT-ID          PIC X(06).               ENH737
008710     05  EARNINGS-DIRECTION-IND          PIC X.                   ENH737
008720         88  EARNINGS-TO-DISTRIB-AGENT VALUE 'D'.                 ENH737
008730         88  EARNINGS-TO-PAID-AGENT    VALUE 'P'.                 ENH737
008800     05  MINIMUM-ASSG-CHK-AMOUNT         PIC S9(9)V99 COMP-3.     ENH688
008810     05  MINIMUM-ASSG-EFT-AMOUNT         PIC S9(9)V99 COMP-3.     ENH688
           05  DATAMART-IND                    PIC X.                   ENH953
               88  DATAMART-INSTALLED        VALUE 'Y'.                 ENH953
           05  DELETE-AFTER-DAYS               PIC S9(03)  COMP-3.      ENH905
008900*    05  FILLER                       PIC X(03).                  ENH688
009000*    05  FILLER                       PIC X(11).                  ENH737
      ********** MOD019 **** MDR **** START ***************************
           05  MINIMUM-EFT-AMOUNT              PIC S9(9)V99 COMP-3.
      ********** MOD019 **** MDR **** END   ***************************
      ***** MOD078 ***** RMARTI14 *** START ****************************MOD078
           05  ADVANCE-TAXABLE-IND             PIC X.                   MOD078
               88  VALID-ADV-TAXABLE-VALUES VALUES 'Y' 'N'.             MOD078
               88  ADVANCE-TAXABLE          VALUE 'Y'.                  MOD078
               88  ADVANCE-NOT-TAXABLE      VALUE 'N'.                  MOD078
      ***** MOD078 ***** RMARTI14 *** END   ****************************MOD078
