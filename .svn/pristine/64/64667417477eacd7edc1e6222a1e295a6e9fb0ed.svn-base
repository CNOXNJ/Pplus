000100*& DOS 01                                                                 
000200*01  DSS-POLICY-HIERARCHY.                                                
000300*======================================== =======================*        
000400*               E + S   M O D I F I C A T I O N S                *        
000500*=================================================================        
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *        
000700* -------- ----- ----  -------------------------------------------        
000800* ENH1.5    11/08/2002  8422  DATA INTEGRITY                     *        
000900* PP0810  Z002047 12/07 THIS COPYBOOK IS CREATED USING THE       * PP0810 
001000*                       LINKAGE SECTION OF SERVICE LAYER         * PP0810 
001100*                       MODULE OTXOPH1                           * PP0810 
      * SPR7507 CT07962 11/08 CHANGE TO RETURN AGENT NAME INFORMATION  * SPR7507
      *                       SIMILAR TO HOW DONE FOR EVENT E0224      * SPR7507
      *                       (MODULE XGDONF1/COPYBOOK CXGDONF1) TO    * SPR7507
      *                       ENHANCE PERFORMANCE (CHANGES TO FRONT END* SPR7507
      *                       ALSO APPLY SO THAT E0224 IS NO LONGER    * SPR7507
      *                       CALLED SEPARATELY FOR EACH HIERARCHY     * SPR7507
      *                       AGENT)                                   * SPR7507
      * ENH905  Z002135 02/09 LICENSING AND APPOINTMENT                * ENH905 
      * SPR1725 CT07962 06/09 MAKE CERTAIN FIELDS MORE UNIQUE TO       * SPR1725
      *                       RESOLVE CERTAIN DISPLAY ISSUES           * SPR1725
001200*=================================================================        
001300   03  NUMBER-OF-OCCURRENCES                PIC 999.                      
001400   03  POLICY-HIERARCHY  OCCURS 20 TIMES.                                 
001500       05  XALTERNATE-PHR-KEY               PIC X(56).                    
001600       05  PHR-KEY.                                                       
001700           10  COMPANY-CODE                 PIC X(03).                    
001800           10  POLICY-NUMBER                PIC X(15).                    
001900           10  PRODUCER-GROUP-CODE          PIC X(02).                    
002000           10  LEVEL1-AGENT-ROLE-CODE       PIC X(02).                    
002100           10  LEVEL1-AGENT-ID              PIC X(10).                    
002200           10  LEVEL1-AGENT-PROFILE         PIC X(03).                    
002300           10  TERMINATION-DATE             PIC 9(08).                    
002400           10  HIERARCHY-LEVEL              PIC X(02).                    
002500           10  AGENT-ID                     PIC X(10).                    
002600           10  AGENT-PROFILE                PIC X(03).                    
002700       05  LAST-CHANGE-OPERATOR             PIC X(08).                    
002800       05  LAST-CHANGE-DATE                 PIC 9(8).                     
002900       05  PAY-AGENT-HIERARCHY.                                           
003000           10  HIERARCHY-EFFECTIVE-DATE     PIC 9(08).                    
003100           10  ADVANCE-BALANCE              PIC S9(9)V99 COMP-3.          
003200           10  CONTRACT-TYPE-CODE           PIC X(6).                     
003300           10  FIRST-YR-COMMISSIONS.                                      
003400               15  CATEGORY1-COMMSSIONS     PIC S9(9)V99 COMP-3.          
003500               15  CATEGORY2-COMMSSIONS     PIC S9(9)V99 COMP-3.          
003600               15  CATEGORY3-COMMSSIONS     PIC S9(9)V99 COMP-3.          
003700               15  DUMP-IN-COMMISSIONS      PIC S9(9)V99 COMP-3.          
003800           10  RENEWAL-COMMISSIONS.                                       
003900*              15  CATEGORY1-COMMSSIONS     PIC S9(9)V99 COMP-3.   SPR1725
004000*              15  CATEGORY2-COMMSSIONS     PIC S9(9)V99 COMP-3.   SPR1725
004100*              15  CATEGORY3-COMMSSIONS     PIC S9(9)V99 COMP-3.   SPR1725
004200*              15  DUMP-IN-COMMISSIONS      PIC S9(9)V99 COMP-3.   SPR1725
                     15  CATEGRY1-COMMSSIONS      PIC S9(9)V99 COMP-3.   SPR1725
                     15  CATEGRY2-COMMSSIONS      PIC S9(9)V99 COMP-3.   SPR1725
                     15  CATEGRY3-COMMSSIONS      PIC S9(9)V99 COMP-3.   SPR1725
                     15  DMP-IN-COMMISSIONS       PIC S9(9)V99 COMP-3.   SPR1725
004300           10  ASSET-BASED-COMMISSIONS      PIC S9(9)V99 COMP-3.          
004400           10  COI-COMMISSIONS              PIC S9(9)V99 COMP-3.          
004500           10  SURRENDER-COMMISSIONS        PIC S9(9)V99 COMP-3.          
004600           10  NEXT-SCHD-RECOUP-DATE        PIC 9(8).                     
004700           10  SERVICE-FEES.                                              
004800               15  CAT1-COMMISSIONS        PIC S9(9)V99 COMP-3.           
004900               15  CAT2-COMMISSIONS        PIC S9(9)V99 COMP-3.           
005000               15  CAT3-COMMISSIONS        PIC S9(9)V99 COMP-3.           
005100               15  DUMPIN-COMMISSIONS      PIC S9(9)V99 COMP-3.           
005200           10  EXPENSE-ALLOWANCE           PIC S9(9)V99 COMP-3.           
005300           10  SURR-EXPENSE-ALLOWANCE      PIC S9(9)V99 COMP-3.           
005400       05  CPM-COUNTER                     PIC S9(3) COMP-3.              
005500       05  WACC-INDICATOR                  PIC X.                         
             05  FILLER                          PIC X(54).                     
005700       05  RETAINED-COMMISSIONS-BAL        PIC S9(9)V99 COMP-3.           
005800       05  COMMISSION-RATE-OR              PIC S9(3)V9(6) COMP-3.         
005900       05  TABLE-ENTRY-OR                  PIC X(3).                      
006000       05  OVERRIDE-INDICATOR              PIC X.                         
006100*      05  AGENT-NAME                      PIC X(60).              SPR7507
             05  SEX-CODE                        PIC X.                  SPR7507
             05  CORPORATE-NAME                  PIC X(80).              SPR7507
             05  AGENT-NAME.                                             SPR7507
                 10  LAST-NAME                   PIC X(35).              SPR7507
                 10  FIRST-NAME                  PIC X(25).              SPR7507
                 10  NAME-PREFIX                 PIC X(10).              SPR7507
                 10  NAME-SUFFIX                 PIC X(10).              SPR7507
006200       05  TIME-STAMP                      PIC X(26).             ENH1.5  
             05  COVERAGE-PHASE-ENTRIES          OCCURS 99 TIMES.        ENH905 
                 10  COVERAGE-PHASE              PIC XX.                 ENH905 
                 10  VALIDATION-INDICATOR        PIC X.                  ENH905 
             05  SEQUENCE-NO-ENTRIES             OCCURS 40 TIMES.        ENH905 
                 10  SEQUENCE-NO                 PIC XX.                 ENH905 
                 10  VALIDATION-INDICATOR        PIC X.                  ENH905 
006300*      05  FILLER                          PIC X(278).             SPR7507
159771       05  LICENSE-ERROR-CODE              PIC X(04).                     
159771       05  FILLER                          PIC X(173).             SPR7507
